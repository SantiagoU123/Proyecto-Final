document.addEventListener('DOMContentLoaded', function() {
    const menuBtn = document.querySelector('.mi-btn-menu');
    const dropdown = document.querySelector('.mi-dropdown-menu');
    
    if (menuBtn && dropdown) {
        menuBtn.addEventListener('click', function() {
            dropdown.classList.toggle('active');
        });
    }
});