const api = '/api';

async function loadBooks(){
  const q = document.getElementById('search').value || '';
  const res = await fetch(`${api}/books${q?`?q=${encodeURIComponent(q)}`:''}`);
  const books = await res.json();
  const list = document.getElementById('book-list');
  list.innerHTML = '';
  books.forEach(b => {
    const li = document.createElement('li');
    li.innerHTML = `<div><strong>${b.title}</strong> <span class="muted">by ${b.author}</span></div>`;
    const actions = document.createElement('div');
    const check = document.createElement('button');
    check.textContent = b.available? 'Checkout' : 'Unavailable';
    check.disabled = !b.available;
    check.onclick = () => checkoutBook(b.id);
    actions.appendChild(check);
    li.appendChild(actions);
    list.appendChild(li);
  });
}

async function addBook(){
  const title = document.getElementById('title').value;
  const author = document.getElementById('author').value;
  const isbn = document.getElementById('isbn').value;
  const res = await fetch(`${api}/books`, {method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify({title,author,isbn})});
  if (res.ok){ document.getElementById('add-book-form').reset(); loadBooks(); }
}

async function loadMembers(){
  const res = await fetch(`${api}/members`);
  const members = await res.json();
  const list = document.getElementById('member-list');
  list.innerHTML = '';
  members.forEach(m => {
    const li = document.createElement('li');
    li.textContent = `${m.name} (${m.email})`;
    list.appendChild(li);
  });
}

async function addMember(){
  const name = document.getElementById('mname').value;
  const email = document.getElementById('memail').value;
  const res = await fetch(`${api}/members`, {method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify({name,email})});
  if (res.ok){ document.getElementById('add-member-form').reset(); loadMembers(); }
}

async function loadLoans(){
  const res = await fetch(`${api}/loans`);
  const loans = await res.json();
  const list = document.getElementById('loan-list');
  list.innerHTML = '';
  loans.forEach(l => {
    const li = document.createElement('li');
    li.innerHTML = `${l.book.title} → ${l.member.name} <button onclick="returnLoan(${l.id})">Return</button>`;
    list.appendChild(li);
  });
}

async function checkoutBook(bookId){
  const memberId = prompt('Enter member ID to checkout for (e.g. 1):');
  if (!memberId) return;
  const res = await fetch(`${api}/loans/checkout?bookId=${bookId}&memberId=${memberId}`, {method:'POST'});
  if (res.ok) { loadBooks(); loadLoans(); alert('Checked out'); }
  else { const txt = await res.text(); alert('Error: '+txt); }
}

async function returnLoan(loanId){
  const res = await fetch(`${api}/loans/${loanId}/return`, {method:'PUT'});
  if (res.ok){ loadBooks(); loadLoans(); } else { alert('Return failed'); }
}

// init
window.onload = () => { loadBooks(); loadMembers(); loadLoans(); };
