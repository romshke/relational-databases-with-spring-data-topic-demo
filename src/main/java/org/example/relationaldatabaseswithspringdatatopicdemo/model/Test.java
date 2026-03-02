package org.example.relationaldatabaseswithspringdatatopicdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.List;

@Entity
public class Test {
    @Id
    private Long id;

    String s;
    Integer i;
    List<Integer> l;

    public Test() {
    }
}
