package com.example.lifecycle// Thay bằng tên package của bạn

import android.graphics.Color
import android.graphics.drawable.Drawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import com.example.lifecycle.databinding.ActivityMainBinding // Import View Binding
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    // Khai báo biến binding
    private lateinit var binding: ActivityMainBinding

    // Dùng Map để lưu lại màu nền mặc định của các view
    private val defaultBackgrounds = mutableMapOf<View, Drawable?>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Khởi tạo binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Lưu lại màu nền mặc định
        cacheDefaultBackgrounds()

        // Cài đặt sự kiện cho Lịch
        setupCalendar()

        // Cài đặt sự kiện cho nút Register
        setupRegistration()
    }

    /**
     * Lưu lại màu nền mặc định của các view cần validate
     */
    private fun cacheDefaultBackgrounds() {
        defaultBackgrounds[binding.etFirstName] = binding.etFirstName.background
        defaultBackgrounds[binding.etLastName] = binding.etLastName.background
        defaultBackgrounds[binding.rgGender] = binding.rgGender.background
        defaultBackgrounds[binding.etBirthday] = binding.etBirthday.background
        defaultBackgrounds[binding.etAddress] = binding.etAddress.background
        defaultBackgrounds[binding.etEmail] = binding.etEmail.background
        defaultBackgrounds[binding.cbTerms] = binding.cbTerms.background
    }

    /**
     * Cài đặt logic cho việc chọn ngày sinh
     */
    private fun setupCalendar() {
        // Sự kiện nhấn nút "Select"
        binding.btnSelectDate.setOnClickListener { 
            if (binding.calendarContainer.visibility == View.VISIBLE) {
                binding.calendarContainer.visibility = View.GONE
            } else {
                binding.calendarContainer.visibility = View.VISIBLE
                // Scroll to the bottom to make sure the calendar is visible
                binding.scrollView.post {
                    binding.scrollView.fullScroll(View.FOCUS_DOWN)
                }
            }
        }

        // Sự kiện khi người dùng chọn ngày...
        binding.calendarView.setOnDateChangeListener { view, year, month, dayOfMonth ->
            val selectedDate = "$dayOfMonth/${month + 1}/$year"
            binding.etBirthday.setText(selectedDate)
            binding.calendarContainer.visibility = View.GONE
        }
    }

    /**
     * Cài đặt logic cho nút "Register"
     */
    private fun setupRegistration() {
        binding.btnRegister.setOnClickListener {
            if (validateInputs()) {
                // Nếu tất cả thông tin hợp lệ
                Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
                // (Ở đây bạn có thể thêm logic gửi dữ liệu đi, v.v.)
            } else {
                // Nếu có thông tin bị thiếu
                Toast.makeText(this, "Vui lòng điền đầy đủ thông tin.", Toast.LENGTH_LONG).show()
            }
        }
    }

    /**
     * Kiểm tra tất cả các trường thông tin
     * @return true nếu tất cả hợp lệ, false nếu có lỗi
     */
    private fun validateInputs(): Boolean {
        // Reset tất cả màu nền về mặc định trước khi kiểm tra
        resetErrorStyles()

        var isValid = true

        // 1. Kiểm tra First Name
        if (binding.etFirstName.text.isBlank()) {
            setErrorStyle(binding.etFirstName)
            isValid = false
        }

        // 2. Kiểm tra Last Name
        if (binding.etLastName.text.isBlank()) {
            setErrorStyle(binding.etLastName)
            isValid = false
        }

        // 3. Kiểm tra Gender
        if (binding.rgGender.checkedRadioButtonId == -1) { // -1 nghĩa là chưa chọn
            setErrorStyle(binding.rgGender)
            isValid = false
        }

        // 4. Kiểm tra Birthday
        if (binding.etBirthday.text.isBlank()) {
            setErrorStyle(binding.etBirthday)
            isValid = false
        }

        // 5. Kiểm tra Address
        if (binding.etAddress.text.isBlank()) {
            setErrorStyle(binding.etAddress)
            isValid = false
        }

        // 6. Kiểm tra Email
        if (binding.etEmail.text.isBlank()) {
            setErrorStyle(binding.etEmail)
            isValid = false
        }
        // (Bạn có thể thêm kiểm tra định dạng email ở đây)

        // 7. Kiểm tra Terms
        if (!binding.cbTerms.isChecked) {
            setErrorStyle(binding.cbTerms)
            // Đổi cả màu chữ cho CheckBox để dễ thấy hơn
            binding.cbTerms.setTextColor(Color.RED)
            isValid = false
        }

        return isValid
    }

    /**
     * Đặt màu nền của view thành màu đỏ
     */
    private fun setErrorStyle(view: View) {
        view.setBackgroundColor(Color.RED)
    }

    /**
     * Khôi phục lại màu nền mặc định cho tất cả các view
     */
    private fun resetErrorStyles() {
        for ((view, background) in defaultBackgrounds) {
            view.background = background
        }
        // Khôi phục cả màu chữ cho CheckBox
        binding.cbTerms.setTextColor(Color.BLACK)
    }
}
