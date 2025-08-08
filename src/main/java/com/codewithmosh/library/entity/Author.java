package com.codewithmosh.library.entity;
import jakarta.persistence.*;

@Entity
public class Author {

    @Id
    @SequenceGenerator(name = "autor_sequence", sequenceName = "autor_sequence",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "autor_sequence")
    private Long id;

    @Column(name = "name")
    private String name;
    @Column(name = "surname")
    private String surname;

    public Author() {

    }

    public Author(String name, String surname) {

        this.name = name;
        this.surname = surname;
    }

    public Long getId() {

        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public String getSurname() {

        return surname;
    }

    public void setSurname(String surname) {

        this.surname = surname;
    }

    @Override
    public String toString() {

        return "Autor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }

}
