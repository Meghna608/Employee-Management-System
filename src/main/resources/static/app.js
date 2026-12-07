
const API = '/api/employees';
let employees = [];

async function load() {
    try {
        const r = await fetch(API);
        if (!r.ok) throw Error();
        employees = await r.json();
        render();
    } catch (e) {
        toast('Cannot connect. Check Spring Boot and MySQL.');
    }
}

function render() {
    const q = document.getElementById('search').value.toLowerCase();

    const filtered = employees.filter(e =>
        (e.name || '').toLowerCase().includes(q) ||
        (e.email || '').toLowerCase().includes(q)
    );

    document.getElementById('rows').innerHTML = filtered.map(e => `
        <tr>
            <td>${e.id}</td>
            <td>${esc(e.name)}</td>
            <td>${esc(e.email)}</td>
            <td>${esc(e.department)}</td>
            <td>${esc(e.designation)}</td>
            <td>${e.salary ?? ''}</td>
            <td>${e.joiningDate || ''}</td>
            <td>
                <button onclick="edit(${e.id})">Edit</button>
                <button onclick="removeEmployee(${e.id})">Delete</button>
            </td>
        </tr>
    `).join('');

    document.getElementById('count').textContent =
        `Showing ${filtered.length} of ${employees.length} employees`;
}

function esc(s) {
    return String(s ?? '').replace(/[&<>"]/g, c =>
        ({'&':'&amp;', '<':'&lt;', '>':'&gt;', '"':'&quot;'}[c])
    );
}

document.getElementById('employeeForm').addEventListener('submit', async ev => {
    ev.preventDefault();

    const id = document.getElementById('id').value;

    const data = {
        name: document.getElementById('name').value,
        email: document.getElementById('email').value,
        department: document.getElementById('department').value,
        designation: document.getElementById('designation').value,
        salary: Number(document.getElementById('salary').value),
        joiningDate: document.getElementById('joiningDate').value
    };

    try {
        const r = await fetch(API + (id ? '/' + id : ''), {
            method: id ? 'PUT' : 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(data)
        });

        if (!r.ok) throw Error(await r.text());

        clearForm();
        await load();
        toast(id ? 'Employee updated' : 'Employee added successfully');

    } catch (e) {
        toast('Save failed. Check server/database and unique email.');
    }
});

function edit(id) {
    const e = employees.find(x => x.id === id);
    if (!e) return;

    document.getElementById('id').value = e.id;
    document.getElementById('name').value = e.name || '';
    document.getElementById('email').value = e.email || '';
    document.getElementById('department').value = e.department || '';
    document.getElementById('designation').value = e.designation || '';
    document.getElementById('salary').value = e.salary ?? '';
    document.getElementById('joiningDate').value = e.joiningDate || '';

    document.getElementById('formTitle').textContent = 'Update Employee';

    window.scrollTo({top: 0, behavior: 'smooth'});
}

async function removeEmployee(id) {
    if (!confirm('Delete this employee?')) return;

    try {
        const r = await fetch(API + '/' + id, {method: 'DELETE'});
        if (!r.ok) throw Error();

        await load();
        toast('Employee deleted');

    } catch (e) {
        toast('Delete failed');
    }
}

function clearForm() {
    document.getElementById('employeeForm').reset();
    document.getElementById('id').value = '';
    document.getElementById('formTitle').textContent = 'Add Employee';
}

function toast(msg) {
    const t = document.getElementById('toast');
    t.textContent = msg;
    t.style.display = 'block';
    setTimeout(() => t.style.display = 'none', 2800);
}

load();
