Feature: Login Pengguna
  Sebagai pengguna terdaftar saucedemo.com,
  saya ingin dapat masuk ke sistem menggunakan akun yang valid,
  sehingga saya bisa mengakses halaman produk.

  Background:
    Given Pengguna membuka halaman login

  @smoke
  Scenario: Login berhasil dengan kredensial yang valid
    When Pengguna memasukkan username "standard_user" dan password "secret_sauce"
    And  Pengguna menekan tombol login
    Then Pengguna seharusnya diarahkan ke halaman Products

  @negative
  Scenario: Login gagal dengan username yang tidak terdaftar
    When Pengguna memasukkan username "invalid_user" dan password "secret_sauce"
    And  Pengguna menekan tombol login
    Then Pengguna seharusnya melihat pesan error yang mengandung "Username and password do not match"

  @negative
  Scenario: Login gagal dengan password yang salah
    When Pengguna memasukkan username "standard_user" dan password "wrong_password"
    And  Pengguna menekan tombol login
    Then Pengguna seharusnya melihat pesan error yang mengandung "Username and password do not match"

  @smoke @negative
  Scenario: Login gagal dengan akun yang dikunci oleh sistem
    When Pengguna memasukkan username "locked_out_user" dan password "secret_sauce"
    And  Pengguna menekan tombol login
    Then Pengguna seharusnya melihat pesan error yang mengandung "Sorry, this user has been locked out"

  @negative
  Scenario Outline: Login gagal dengan input yang tidak lengkap
    When Pengguna memasukkan username "<username>" dan password "<password>"
    And  Pengguna menekan tombol login
    Then Pengguna seharusnya melihat pesan error yang mengandung "<pesan_error_yang_diharapkan>"

    Examples:
      | username      | password     | pesan_error_yang_diharapkan |
      |               |              | Username is required        |
      |               | secret_sauce | Username is required        |
      | standard_user |              | Password is required        |
