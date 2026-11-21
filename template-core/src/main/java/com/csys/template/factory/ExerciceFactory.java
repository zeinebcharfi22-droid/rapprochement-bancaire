package com.csys.template.factory;

import com.csys.template.domain.Exercice;
import com.csys.template.domain.ExercicePK;
import com.csys.template.dto.ExerciceDTO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Convertit les exercices entre les entités JPA et les DTO échangés avec l'API.
 */
public class ExerciceFactory {

    /**
     * Copie un exercice et les composantes de sa clé dans un DTO.
     *
     * @param exercice entité source, éventuellement nulle
     * @return DTO correspondant, ou {@code null} si l'entité est nulle
     */
    public static ExerciceDTO exerciceToExerciceDTO(Exercice exercice) {
        if (exercice == null) {
            return null;
        }
        ExerciceDTO dto = new ExerciceDTO();
        if (exercice.getExercicePK() != null) {
            dto.setCodeSoc(exercice.getExercicePK().getCodeSoc());
            dto.setExercice(exercice.getExercicePK().getExercice());
        }
        dto.setDateD(exercice.getDateD());
        dto.setDateF(exercice.getDateF());
        dto.setDefaultExercice(exercice.isDefaultExercice());
        dto.setCloturer(exercice.isCloturer());
        return dto;
    }

    /**
     * Construit une entité à partir d'un DTO et recrée sa clé composée lorsque
     * les deux codes sont présents.
     *
     * @param dto données reçues, éventuellement nulles
     * @return entité correspondante, ou {@code null} si le DTO est nul
     */
    public static Exercice exerciceDTOToExercice(ExerciceDTO dto) {
        if (dto == null) {
            return null;
        }
        Exercice exercice = new Exercice();
        if (dto.getCodeSoc() != null && dto.getExercice() != null) {
            exercice.setExercicePK(new ExercicePK(dto.getCodeSoc(), dto.getExercice()));
        }
        exercice.setDateD(dto.getDateD());
        exercice.setDateF(dto.getDateF());
        exercice.setDefaultExercice(dto.isDefaultExercice());
        exercice.setCloturer(dto.isCloturer());
        return exercice;
    }

    /**
     * Convertit une collection d'exercices en DTO pour une réponse REST.
     *
     * @param exercices entités à convertir
     * @return liste de DTO, vide si la collection source est nulle
     */
    public static Collection<ExerciceDTO> exerciceToExerciceDTOs(Collection<Exercice> exercices) {
        List<ExerciceDTO> dtos = new ArrayList<>();
        if (exercices != null) {
            exercices.forEach(e -> dtos.add(exerciceToExerciceDTO(e)));
        }
        return dtos;
    }
}
