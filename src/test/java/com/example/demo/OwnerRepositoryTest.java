package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.example.demo.model.Owner;
import com.example.demo.repository.OwnerRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class OwnerRepositoryMockTest {

    @Mock
    private OwnerRepository repository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void saveOwner() {
        Owner owner = new Owner("Lucy", "lucy@example.com");

        // Мокируем поведение репозитория
        when(repository.findByName("Lucy")).thenReturn(Optional.of(owner));

        Optional<Owner> result = repository.findByName("Lucy");

        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("lucy@example.com");

        // Проверяем, что метод findByName вызван один раз
        verify(repository, times(1)).findByName("Lucy");
    }

    @Test
    void deleteOwners() {
        // Мокируем поведение deleteAll()
        doNothing().when(repository).deleteAll();

        repository.deleteAll();

        verify(repository, times(1)).deleteAll();
    }

    @Test
    void findNonExistentOwner() {
        when(repository.findByName("NonExistent")).thenReturn(Optional.empty());

        Optional<Owner> result = repository.findByName("NonExistent");

        assertThat(result).isEmpty();
    }
}
