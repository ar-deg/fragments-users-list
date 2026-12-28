package com.example.myapplication6

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication6.databinding.ActivityMainBinding

/*
Написать приложение, которое будет отображать список пользователей(4 элемента)
с полями фото/имя/фамилия/номер телефона.

При нажатии на элемент списка должна открываться страница для
редактирования информации о пользователе. Для реализации использовать фрагменты.

1. Создать фрагмент "Список пользователей", который будет содержать список пользователей с данными

2. Создать фрагмент "Редактирование информации о Пользователе", который будет содержать всю
доступную информацию о выбранном пользователе, с возможностью ее редактирования.

3. Реализовать навигацию между фрагментами при помощи стандартных механизмов навигации для фрагментов.

4. Обеспечить возможность редактирования информации о пользователе, также ее сохранения и ее
обновленная информация) отображения на экране "Список пользователей", с помощью FragmentResultApi
 */
class MainActivity : AppCompatActivity(), FragmentUsersNavigationListener,
    FragmentRedactorNavigationListener {
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.placeHolder) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        if (supportFragmentManager.findFragmentById(R.id.place_holder) == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.place_holder, FragmentUsersList.newInstance())
                .commit()
        }
    }

    override fun backToFrUsListWithChanges() {
        supportFragmentManager.popBackStack()
    }

    override fun onClickUser(user: User) {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.place_holder, FragmentRedactorList.newInstance(user))
            .addToBackStack(FragmentRedactorList.FRAGMENT_REDACTOR_LIST_TAG)
            .commit()
    }
}