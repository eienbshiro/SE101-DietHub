document.addEventListener('DOMContentLoaded', function() {
  const usernameField = document.getElementById('username');
  const passwordField = document.getElementById('password');
  const signinButton = document.getElementById('signin-button');
  const togglePassword = document.getElementById('togglePassword');

  function attemptSignIn() {
    if (usernameField.value.trim() !== '' && passwordField.value.trip() !== '') {
      window.location.href = 'homepage.html';
    } else {
      alert('Please enter a username or email address.');
    }
  }

  signinButton.addEventListener('click', attemptSignIn);

  passwordField.addEventListener('keypress', function(event) {
    if (event.key === 'Enter') {
      attemptSignIn();
    }
  });

  togglePassword.addEventListener('click', function() {
    const type = passwordField.getAttribute('type') === 'password' ? 'text' : 'password';
    passwordField.setAttribute('type', type);

    // Toggle the eye icon
    this.querySelector('i').classList.toggle('fa-eye');
    this.querySelector('i').classList.toggle('fa-eye-slash');
  });
});
  