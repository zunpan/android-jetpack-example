package com.example.room;

import android.app.AlertDialog;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private StudentAdapter adapter;
    private StudentDao studentDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MyDatabase db = MyDatabase.getInstance(this);
        studentDao = db.getStudentDao();

        adapter = new StudentAdapter();
        RecyclerView recyclerView = findViewById(R.id.rv_student_list);
        recyclerView.setAdapter(adapter);

        refreshData();

        findViewById(R.id.btn_add_student).setOnClickListener(v -> {
            showEditDialog(null);
        });

        adapter.setOnItemLongClickListener(student -> {
            new AlertDialog.Builder(this)
                    .setTitle("操作学生：" + student.name)
                    .setItems(new String[]{"更新", "删除"}, (dialog, which) -> {
                        if (which == 0) {
                            // 更新
                            showEditDialog(student);
                        } else {
                            // 删除
                            new DeleteTask().execute(student);
                        }
                    }).show();
        });
    }

    private void refreshData() {
        new QueryTask().execute();
    }

    private class InsertTask extends AsyncTask<Student, Void, Void> {
        @Override
        protected Void doInBackground(Student... students) {
            studentDao.insertStudent(students[0]);
            return null;
        }

        @Override
        protected void onPostExecute(Void unused) {
            refreshData();
        }
    }

    private class DeleteTask extends AsyncTask<Student, Void, Void> {
        @Override
        protected Void doInBackground(Student... students) {
            studentDao.deleteStudent(students[0]);
            return null;
        }

        @Override
        protected void onPostExecute(Void unused) {
            refreshData();
        }
    }

    private class UpdateTask extends AsyncTask<Student, Void, Void> {
        @Override
        protected Void doInBackground(Student... students) {
            studentDao.updateStudent(students[0]);
            return null;
        }

        @Override
        protected void onPostExecute(Void unused) {
            refreshData();
        }
    }

    private class QueryTask extends AsyncTask<Void, Void, List<Student>> {
        @Override
        protected List<Student> doInBackground(Void... voids) {
            return studentDao.getStudentList();
        }

        @Override
        protected void onPostExecute(List<Student> students) {
            adapter.setStudents(students);
        }
    }

    private void showEditDialog(Student student) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_student, null);

        final EditText etName = view.findViewById(R.id.et_name);
        final EditText etAge = view.findViewById(R.id.et_age);

        if (student != null) {
            etName.setText(student.name);
            etAge.setText(student.age);
            builder.setTitle("修改学生信息");
        } else {
            builder.setTitle("添加学生");
        }

        builder.setView(view);
        builder.setPositiveButton("确定", (dialog, which) -> {
            String name = etName.getText().toString();
            String age = etAge.getText().toString();
            if (student == null) {
                new InsertTask().execute(new Student(name, age));
            } else {
                student.name = name;
                student.age = age;
                new UpdateTask().execute(student);
            }
        });
        builder.setNegativeButton("取消", null);
        builder.show();
    }
}
