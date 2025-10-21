package com.fipin.fipin_backend.services;

import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.ArgumentMatchers.any;

import com.fipin.fipin_backend.data.DisciplinesDTO;
import com.fipin.fipin_backend.models.DisciplinesModel;
import com.fipin.fipin_backend.repositories.DisciplinesRepository;

@ExtendWith(MockitoExtension.class)
public class DisciplineServiceTest {
    
    @Mock
    private DisciplinesRepository disciplinesRepository;
    
    @InjectMocks
    private DisciplineService disciplineService;

    @Test
    public void shouldFindDiscipline() {
        UUID id = UUID.randomUUID();
        DisciplinesModel discipline = new DisciplinesModel();
        discipline.setName("Mathematics");
        discipline.setCode("MATH101");
        discipline.setId(id);
        discipline.setCreated_at(Instant.now());
        when(disciplinesRepository.findById(id)).thenReturn(Optional.of(discipline));
        DisciplinesModel disciplineCreated = disciplineService.findDiscipline(id);
        assert(disciplineCreated.getName().equals("Mathematics"));
        assert(disciplineCreated.getCode().equals("MATH101"));
        assert(disciplineCreated.getId().equals(id));
    }

    @Test
    public void shouldNotFindDiscipline() {
        UUID id = UUID.randomUUID();
        when(disciplinesRepository.findById(id)).thenReturn(Optional.empty());
        try {
            disciplineService.findDiscipline(id);
            assert(false);
        } catch (Exception e) {
            assert(e instanceof RuntimeException);
        }
    }

    @Test
    public void shouldCreateDiscipline() {
        UUID id = UUID.randomUUID();
        DisciplinesDTO disciplinesDTO = new DisciplinesDTO(id, "Mathematic", "MATH101", Instant.now(), null, null);
        DisciplinesModel discipline = new DisciplinesModel();
        discipline.setName(disciplinesDTO.name());
        discipline.setCode(disciplinesDTO.code());
        discipline.setId(disciplinesDTO.id());
        discipline.setCreated_at(disciplinesDTO.created_at());
        when(disciplinesRepository.existsById(id)).thenReturn(false);
        when(disciplinesRepository.save(any(DisciplinesModel.class))).thenReturn(discipline);
        DisciplinesModel disciplineCreated = disciplineService.createDiscipline(disciplinesDTO);
        assert(disciplineCreated.getName().equals("Mathematic"));
        assert(disciplineCreated.getCode().equals("MATH101"));
        assert(disciplineCreated.getId().equals(id));
    }

    @Test
    public void shouldNotCreateDisciplineWhenAlreadyExists() {
        UUID id = UUID.randomUUID();
        DisciplinesDTO disciplinesDTO = new DisciplinesDTO(id, "Mathematic", "MATH101", Instant.now(), null, null);
        when(disciplinesRepository.existsById(id)).thenReturn(true);
        try {
            disciplineService.createDiscipline(disciplinesDTO);
            assert(false);
        } catch (Exception e) {
            assert(e instanceof RuntimeException);
        }
    }

    @Test
    public void shouldUpdateDiscipline() {
       UUID id = UUID.randomUUID();
       DisciplinesDTO disciplinesDTO = new DisciplinesDTO(id, "Mathematics", "MATH101", Instant.now(), null, null);
       DisciplinesModel discipline = new DisciplinesModel();
       discipline.setName("Mathematics");
       discipline.setCode("MATH101");
       discipline.setId(id);
       discipline.setCreated_at(Instant.now());
       when(disciplinesRepository.save(any(DisciplinesModel.class))).thenReturn(discipline);
       DisciplinesModel created = disciplineService.createDiscipline(disciplinesDTO);
       assert(created.getName().equals("Mathematics"));
       DisciplinesDTO disciplinesDTO2 = new DisciplinesDTO(id, "Mathematics Updated", "MATH101", Instant.now(), null, null);
       DisciplinesModel discipline2 = new DisciplinesModel();
        discipline2.setName("Mathematics Updated");
        discipline2.setCode("MATH101");
        discipline2.setId(id);
        discipline2.setCreated_at(Instant.now());
        when(disciplinesRepository.findById(id)).thenReturn(Optional.of(discipline));
        when(disciplinesRepository.saveAndFlush(any(DisciplinesModel.class))).thenReturn(discipline2);
        DisciplinesModel updated = disciplineService.updateDiscipline(id, disciplinesDTO2);
        assert(updated.getName().equals("Mathematics Updated"));
       assert(updated.getId().equals(id));
    }

    @Test
    public void shouldNotUpdateDisciplineWhenNotExists() {
        UUID id = UUID.randomUUID();
        DisciplinesDTO disciplinesDTO = new DisciplinesDTO(id, "Mathematics", "MATH101", Instant.now(), null, null);
        when(disciplinesRepository.findById(id)).thenReturn(Optional.empty());
        try {
            disciplineService.updateDiscipline(id, disciplinesDTO);
            assert(false);
        } catch (Exception e) {
            assert(e instanceof RuntimeException);
        }
    }

}
