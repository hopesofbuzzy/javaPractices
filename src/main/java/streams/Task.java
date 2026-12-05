package streams;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Task {
    private String name;
    private String surname;

    public Task() {}

    public Task(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    //    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
//    public Task(
//            @JsonProperty("name") String name,
//            @JsonProperty("surname") String surname
//            ) {
//        this.name = name;
//        this.surname = surname;
//    }

    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty("surname")
    public void setSurname(String surname) {
        this.surname = surname;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("surname")
    public String getSurname() {
        return surname;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
