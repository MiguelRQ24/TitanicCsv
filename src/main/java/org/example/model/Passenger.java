package org.example.model;


public class Passenger {
    private final int id;
    private final int survided;
    private final int passangerClass;
    private final String sex;
    private final Double age;
    private final Character embarked;


    public Passenger(int id, int survided, int passangerClass, String sex, Double age, Character embarked) {
        this.id = id;
        this.survided = survided;
        this.passangerClass = passangerClass;
        this.sex = sex;
        this.age = age;
        this.embarked = embarked;
    }

    public Character getEmbarked() {
        return embarked;
    }

    public int getId() {
        return id;
    }

    public int getPassangerClass() {
        return passangerClass;
    }

    public int getSurvided() {
        return survided;
    }

    public Double getAge() {
        return age;
    }

    public String getSex() {
        return sex;
    }

}
