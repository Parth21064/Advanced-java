package data_basa;

class question{
    int id;
    String name;

    String Answer;
    public String getAnswer() {
        return Answer;
    }
    public void setAnswer(String answer) {
        Answer = answer;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public question(int id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public String toString() {
        return "question [id=" + id + ", name=" + name + "]";
    }
 

}

public class jdbc {
    public static void main(String[] args) {
        // System.out.println("Hare krishna");
        question qtn=new question(1,"Strings");
        qtn.setAnswer("Strings");

        System.out.println(qtn.getAnswer()==qtn.getName());

    }
}
