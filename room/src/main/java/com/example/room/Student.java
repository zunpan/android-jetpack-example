package com.example.room;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "student")
public class Student {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id", typeAffinity = ColumnInfo.INTEGER)
    public int id;

    @ColumnInfo(name = "name",typeAffinity = ColumnInfo.TEXT)
    public String name;

    @ColumnInfo(name = "age", typeAffinity = ColumnInfo.TEXT)
    public String age;

    @ColumnInfo(name = "gender", typeAffinity = ColumnInfo.TEXT)
    public String gender;

    /**
     * Room默认使用这个构造器
     * @param id
     * @param name
     * @param age
     */
    public Student(int id, String name, String age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    /**
     * Room只能识别和使用一个构造器，其他构造器用Ignore忽视。Ignore还可以把字段标记成不被Room持久化
     * @param name
     * @param age
     */
    @Ignore
    public Student(String name, String age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

}
