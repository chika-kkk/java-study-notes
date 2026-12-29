(() => {
  const form = document.getElementById("employeeForm");
  const loginIdInput = document.getElementById("loginId");
  const regenIdBtn = document.getElementById("regenIdBtn");
  const nameInput = document.getElementById("name");
  const emailInput = document.getElementById("email");
  const passwordInput = document.getElementById("password");
  const ageInput = document.getElementById("age");
  const heightInput = document.getElementById("height");
  const weightInput = document.getElementById("weight");
  const profileInput = document.getElementById("profile");
  const profileCount = document.getElementById("profileCount");
  const bmiBox = document.getElementById("bmiBox");
  const bmiValue = document.getElementById("bmiValue");
  const bmiLabel = document.getElementById("bmiLabel");

  if (!form) return;

  // 3文字のランダムIDを生成（サーブレット側と同じ文字セット）
  function generateCode(length = 3) {
    const chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    let result = "";
    for (let i = 0; i < length; i++) {
      const idx = Math.floor(Math.random() * chars.length);
      result += chars.charAt(idx);
    }
    return result;
  }

  function setFieldError(input, message) {
    const errorEl = document.querySelector(`[data-error-for="${input.id}"]`);
    if (message) {
      input.classList.add("is-invalid");
      if (errorEl) errorEl.textContent = message;
      return false;
    } else {
      input.classList.remove("is-invalid");
      if (errorEl) errorEl.textContent = "";
      return true;
    }
  }

  function validateField(input) {
    const val = input.value.trim();

    if (input === loginIdInput) {
      if (!val) return setFieldError(input, "ログインIDを入力してください。");
      return setFieldError(input, "");
    }

    if (input === nameInput) {
      if (!val) return setFieldError(input, "氏名を入力してください。");
      return setFieldError(input, "");
    }

    if (input === emailInput) {
      if (!val) return setFieldError(input, "メールアドレスを入力してください。");
      const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
      if (!emailPattern.test(val)) return setFieldError(input, "メールアドレスの形式が正しくありません。");
      return setFieldError(input, "");
    }

    if (input === passwordInput) {
      if (!input.value) return setFieldError(input, "パスワードを入力してください。");
      if (input.value.length < 6) return setFieldError(input, "パスワードは6文字以上で入力してください。");
      return setFieldError(input, "");
    }

    if (input === ageInput && val !== "") {
      const num = Number(val);
      if (Number.isNaN(num) || num < 0 || num > 150) {
        return setFieldError(input, "年齢は0〜150の数値で入力してください。");
      }
      return setFieldError(input, "");
    }

    return setFieldError(input, "");
  }

  function updateProfileCount() {
    if (!profileInput || !profileCount) return;
    const len = profileInput.value.length;
    const max = Number(profileInput.getAttribute("maxlength")) || 300;
    profileCount.textContent = `${len} / ${max}`;
  }

  function updateBmi() {
    if (!heightInput || !weightInput || !bmiBox || !bmiValue || !bmiLabel) return;
    const h = parseFloat(heightInput.value);
    const w = parseFloat(weightInput.value);
    if (h > 0 && w > 0) {
      const meter = h / 100;
      const bmi = w / (meter * meter);
      bmiValue.textContent = bmi.toFixed(1);
      if (bmi < 18.5) {
        bmiLabel.textContent = "低体重";
      } else if (bmi < 25) {
        bmiLabel.textContent = "標準";
      } else {
        bmiLabel.textContent = "やや高め・肥満";
      }
      bmiBox.hidden = false;
    } else {
      bmiBox.hidden = true;
    }
  }

  if (regenIdBtn && loginIdInput) {
    regenIdBtn.addEventListener("click", () => {
      loginIdInput.value = generateCode(3);
      validateField(loginIdInput);
    });
  }

  [loginIdInput, nameInput, emailInput, passwordInput, ageInput, heightInput, weightInput, profileInput].forEach((el) => {
    if (!el) return;
    el.addEventListener("input", () => {
      if (el === profileInput) updateProfileCount();
      if (el === heightInput || el === weightInput) updateBmi();
      if (el.classList.contains("is-invalid")) {
        validateField(el);
      }
    });
    el.addEventListener("blur", () => {
      validateField(el);
    });
  });

  form.addEventListener("submit", (e) => {
    const targets = [loginIdInput, nameInput, emailInput, passwordInput, ageInput].filter(Boolean);
    let isValid = true;
    let firstInvalid = null;

    targets.forEach((el) => {
      const ok = validateField(el);
      if (!ok && !firstInvalid) {
        firstInvalid = el;
      }
      if (!ok) {
        isValid = false;
      }
    });

    if (!isValid) {
      e.preventDefault();
      if (firstInvalid) firstInvalid.focus();
    }
  });

  updateProfileCount();
  updateBmi();
})();