package ua.chnu.response.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.chnu.response.model.ApiResponse;
import ua.chnu.response.model.Item;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ItemResponseServiceTest {
    @Mock
    private ItemStore itemStore;

    @InjectMocks
    private ItemResponseService underTest;

    @Test
    void whenItemIsPresent_getByIdReturnsSuccessApiResponse() {
        Item item = new Item(1L, "Notebook");
        when(itemStore.findById(1L)).thenReturn(Optional.of(item));

        ApiResponse<List<Item>> response = underTest.getById(1L);

        assertAll(
            () -> assertTrue(response.isSuccess()),
            () -> assertEquals(200, response.getStatusCode()),
            () -> assertEquals(List.of(item), response.getData()),
            () -> assertNull(response.getErrorMessage())
        );
    }

    @Test
    void whenItemIsAbsent_getByIdReturns404ApiResponse() {
        when(itemStore.findById(10L)).thenReturn(Optional.empty());

        ApiResponse<List<Item>> response = underTest.getById(10L);

        assertAll(
            () -> assertFalse(response.isSuccess()),
            () -> assertEquals(404, response.getStatusCode()),
            () -> assertEquals(ItemResponseService.ITEM_NOT_FOUND, response.getErrorMessage()),
            () -> assertEquals(Collections.emptyList(), response.getData())
        );
    }

    @Test
    void whenItemsExist_getAllReturnsSuccessApiResponse() {
        List<Item> items = List.of(
            new Item(1L, "Notebook"),
            new Item(2L, "Phone")
        );
        when(itemStore.findAll()).thenReturn(items);

        ApiResponse<List<Item>> response = underTest.getAll();

        assertAll(
            () -> assertTrue(response.isSuccess()),
            () -> assertEquals(200, response.getStatusCode()),
            () -> assertEquals(items, response.getData()),
            () -> assertNull(response.getErrorMessage())
        );
    }

    @Test
    void whenItemsDoNotExist_getAllReturns404AndListIsEmptyMessage() {
        when(itemStore.findAll()).thenReturn(Collections.emptyList());

        ApiResponse<List<Item>> response = underTest.getAll();

        assertAll(
            () -> assertFalse(response.isSuccess()),
            () -> assertEquals(404, response.getStatusCode()),
            () -> assertEquals(ItemResponseService.LIST_IS_EMPTY, response.getErrorMessage()),
            () -> assertEquals(Collections.emptyList(), response.getData())
        );
    }

    @Test
    void whenItemExists_updateReturnsUpdatedItemAsApiResponse() {
        Item updatedItem = new Item(1L, "Notebook Pro");
        when(itemStore.update(1L, updatedItem)).thenReturn(Optional.of(updatedItem));

        ApiResponse<Item> response = underTest.update(1L, updatedItem);

        assertAll(
            () -> assertTrue(response.isSuccess()),
            () -> assertEquals(200, response.getStatusCode()),
            () -> assertEquals(updatedItem, response.getData()),
            () -> assertNull(response.getErrorMessage())
        );
    }

    @Test
    void whenItemDoesNotExist_updateReturns404ApiResponse() {
        Item incomingItem = new Item(5L, "Tablet");
        when(itemStore.update(5L, incomingItem)).thenReturn(Optional.empty());

        ApiResponse<Item> response = underTest.update(5L, incomingItem);

        assertAll(
            () -> assertFalse(response.isSuccess()),
            () -> assertEquals(404, response.getStatusCode()),
            () -> assertEquals(ItemResponseService.ITEM_NOT_FOUND_FOR_UPDATE, response.getErrorMessage()),
            () -> assertNull(response.getData())
        );
    }

    @Test
    void successfulGetByIdResponseMustNotContainErrorMessage() {
        Item item = new Item(7L, "Headphones");
        when(itemStore.findById(7L)).thenReturn(Optional.of(item));

        ApiResponse<List<Item>> response = underTest.getById(7L);

        assertTrue(response.isSuccess());
        assertEquals(List.of(item), response.getData());
        assertNull(response.getErrorMessage());
    }
}
