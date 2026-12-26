package com.example.poojavafx;

public class CreateUser {
    private String firstName;
    private String lastName;
    private String email;
    private String password;

    public CreateUser(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String toString(){

        return this.firstName+","+this.lastName+","+this.email+","+this.password+"\n";
    }

    public static CreateUser fromString(String text){
        // Filan,Fisteku,filan@uni-pr.edu,123456
        String[] texts = text.split(",");
        return new CreateUser(
                texts[0],
                texts[1],
                texts[2],
                texts[3]
        );

    }
}
