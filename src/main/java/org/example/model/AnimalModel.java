
package org.example.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@Entity
@Table(name = "animals")
public class AnimalModel {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    @ManyToOne

    @JoinColumn(name = "owner_id")

    private OwnerModel owner;

    @Override
    public String toString() {
        return "AnimalModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", type='" + type + '\'' +
                ", color='" + color + '\'' +
                ", gender='" + gender + '\'' +
                ", weight=" + weight +
                ", ownerId=" + (owner != null ? owner.getId() : null) +
                '}';
    }
    @Column(nullable = false)
    private String name;
    private int age;
    private String type;
    private String color;
    private String gender;
    private double weight;
    public AnimalModel() {
    }

    public AnimalModel(
            String name,
            int age,
            String type,
            String color,
            String gender,
            double weight
    ) {
        this.name = name;
        this.age = age;
        this.type = type;
        this.color = color;
        this.gender = gender;
        this.weight = weight;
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
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    public String getColor() {
        return color;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
    public OwnerModel getOwner() {
        return owner;
    }

    public void setOwner(OwnerModel owner) {
        this.owner = owner;
    }
}

