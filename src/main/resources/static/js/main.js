$(document).ready(function () {
  // Render thông tin user nếu đã đăng nhập
  $.ajax({
    type: 'GET',
    url: '/users/me',
    dataType: 'json',
    contentType: 'application/json; charset=utf-8',
    beforeSend: function (xhr) {
      if (localStorage.token) {
        xhr.setRequestHeader('Authorization', 'Bearer ' + localStorage.token);
      }
    },
    success: function (data) {
      $("#profile").html(data.fullName);
      $("#images").attr("src", data.images || "");
    },
    error: function () {
      // chưa đăng nhập -> im lặng trang login
    }
  });

  // Login
  $('#Login').click(function () {
    var payload = JSON.stringify({
      email: $('#email').val(),
      password: $('#password').val()
    });
    $.ajax({
      type: 'POST',
      url: '/auth/login',
      dataType: 'json',
      contentType: 'application/json; charset=utf-8',
      data: payload,
      success: function (res) {
        localStorage.token = res.token;
        window.location.href = "/user/profile";
      },
      error: function () {
        alert("Login failed");
      }
    });
  });

  // Logout
  $('#logout').click(function () {
    localStorage.clear();
    window.location.href = "/login";
  });
});
