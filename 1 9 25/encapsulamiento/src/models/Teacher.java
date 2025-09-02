package models;

public class Teacher {

    private String name;
    private Degree degree;


    public Teacher(Degree degree) {

        this.degree = new Degree();
    }
    public Teacher(String name, Degree degree) {
        this.name = name;
        this.degree = degree;
    }

        public Teacher (String name) {
        this.name = name;
        }

}
