const filterBtns = document.querySelectorAll('.filter-btn');
const serviceCards = document.querySelectorAll('.service-card');

filterBtns.forEach(btn => {
    btn.addEventListener('click', () => {
        filterBtns.forEach(b => b.classList.remove('active'));
        btn.classList.add('active');

        const filter = btn.getAttribute('data-filter');

        serviceCards.forEach(card => {
            if (filter === 'all' || card.getAttribute('data-category') === filter) {
                card.style.display = 'flex';
            } else {
                card.style.display = 'none';
            }
        });
    });
});

const selectButtons = document.querySelectorAll('.select-service');
const serviceSelect = document.getElementById('serviceSelect');

selectButtons.forEach(btn => {
    btn.addEventListener('click', () => {
        const chosenService = btn.getAttribute('data-service');
        serviceSelect.value = chosenService;
    });
});

const bookingForm = document.getElementById('bookingForm');
const toast = document.getElementById('toast');

bookingForm.addEventListener('submit', (e) => {
    e.preventDefault();
    toast.style.display = 'block';
    bookingForm.reset();

    setTimeout(() => {
        toast.style.display = 'none';
    }, 4000);
});
