package com.example.room;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {Student.class}, version = 4, exportSchema = true)
public abstract class MyDatabase extends RoomDatabase {

    private static final String DATABASE_NAME = "my_db";

    private static MyDatabase databaseInstance;
    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE student ADD COLUMN gender INTEGER DEFAULT 0");
        }
    };
    static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {

        }
    };
    static final Migration MIGRATION_3_4 = new Migration(3, 4) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("create table temp_student(id integer primary key not null,name text,age text,gender text)");
            database.execSQL("insert into temp_student(id,name,age,gender) select id,name,age,gender from student");
            database.execSQL("drop table student");
            database.execSQL("alter table temp_student rename to student");
        }
    };


    public static synchronized MyDatabase getInstance(Context context) {
        if (databaseInstance == null) {
            databaseInstance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            MyDatabase.class,
                            DATABASE_NAME)
                    // .addMigrations(MIGRATION_1_2,MIGRATION_2_3,MIGRATION_3_4)
                    // 升级失败时会删除数据库，重建最新版本，开发阶段使用
                    // .fallbackToDestructiveMigration()
                    .createFromAsset("databases/students.db")
                    .build();
        }
        return databaseInstance;
    }

    public abstract StudentDao getStudentDao();
}
