package ua.chnu.response.service;

import ua.chnu.response.model.ApiResponse;
import ua.chnu.response.model.Item;

import java.util.Collections;
import java.util.List;

public class ItemResponseService {
    public static final String ITEM_NOT_FOUND = "Item not found";
    public static final String LIST_IS_EMPTY = "List is empty";
    public static final String ITEM_NOT_FOUND_FOR_UPDATE = "Item not found for update";

    private final ItemStore itemStore;

    public ItemResponseService(ItemStore itemStore) {
        this.itemStore = itemStore;
    }

    public ApiResponse<List<Item>> getById(long id) {
        return itemStore.findById(id)
            .map(item -> ApiResponse.success(200, List.of(item)))
            .orElseGet(() -> ApiResponse.failure(404, ITEM_NOT_FOUND, Collections.emptyList()));
    }

    public ApiResponse<List<Item>> getAll() {
        List<Item> items = itemStore.findAll();
        if (items.isEmpty()) {
            return ApiResponse.failure(404, LIST_IS_EMPTY, Collections.emptyList());
        }
        return ApiResponse.success(200, items);
    }

    public ApiResponse<Item> update(long id, Item item) {
        return itemStore.update(id, item)
            .map(updatedItem -> ApiResponse.success(200, updatedItem))
            .orElseGet(() -> ApiResponse.failure(404, ITEM_NOT_FOUND_FOR_UPDATE, null));
    }
}
