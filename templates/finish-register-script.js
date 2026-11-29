document.addEventListener('DOMContentLoaded', function() {
  const profilePicInput = document.getElementById('profilePicture');
  const profilePicPreview = document.getElementById('profilePicPreview');
  const generateButton = document.getElementById('generateButton');
  const diseaseDropdown = document.getElementById('diseaseDropdown');
  const dropdownHeader = document.getElementById('dropdownHeader');

  // Toggle dropdown
  dropdownHeader.addEventListener('click', function() {
    diseaseDropdown.classList.toggle('open');
  });

  // Close dropdown if clicked outside
  document.addEventListener('click', function(e) {
    if (!diseaseDropdown.contains(e.target)) {
      diseaseDropdown.classList.remove('open');
    }
  });

  profilePicInput.addEventListener('change', function(e) {
    const file = e.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = function(e) {
        profilePicPreview.innerHTML = `<img src="${e.target.result}" alt="Profile Picture">`;
      };
      reader.readAsDataURL(file);
    }
  });

  profilePicPreview.addEventListener('click', function() {
    profilePicInput.click();
  });

  generateButton.addEventListener('click', function() {
    if (validateForm()) {
      console.log('Form is valid. Processing...');
    } else {
      alert('Please fill in all required fields.');
    }
  });

  function validateForm() {
    const requiredFields = ['age', 'gender', 'height', 'dietaryPreference', 'activityLevel'];
    
    for (let field of requiredFields) {
      const element = document.getElementById(field);
      if (!element.value) {
        return false;
      }
    }

    const diseaseChecked = document.querySelectorAll('input[name="diseases"]:checked');
    if (diseaseChecked.length === 0) {
      return false;
    }

    return true;
  }
});
