package org.example.ex_05.repository;

import org.example.ex_05.model.Combo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ComboRepository {

    private static final List<Combo> comboList = new ArrayList<>();

    public void save(Combo combo) {
        comboList.add(combo);
    }

    public List<Combo> findAll() {
        return comboList;
    }
}

