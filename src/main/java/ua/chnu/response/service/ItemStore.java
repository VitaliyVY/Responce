package ua.chnu.response.service;

import ua.chnu.response.model.Item;

import java.util.List;
import java.util.Optional;

public interface ItemStore {
    Optional<Item> findById(long id);

    List<Item> findAll();

    Optional<Item> update(long id, Item item);
}
