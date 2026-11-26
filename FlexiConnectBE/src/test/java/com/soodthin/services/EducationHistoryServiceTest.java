package com.soodthin.services;

import com.soodthin.entity.Candidate;
import com.soodthin.entity.EducationHistory;
import com.soodthin.entity.User;
import com.soodthin.repositories.CandidateRepository;
import com.soodthin.repositories.EducationHistoryRepository;
import com.soodthin.services.impl.EducationHistoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.access.AccessDeniedException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EducationHistoryServiceTest {

    @Mock
    private EducationHistoryRepository educationHistoryRepository;

    @Mock
    private CandidateRepository candidateRepository;

    @InjectMocks
    private EducationHistoryServiceImpl educationHistoryService;

    private User userA;
    private Candidate candidateA;
    private Candidate candidateB;
    private EducationHistory eduOfB;
    private EducationHistory eduOfA;

    @BeforeEach
    void setUp() {
        userA = new User();
        userA.setId(1);
        userA.setEmail("a@gmail.com");

        candidateA = new Candidate();
        candidateA.setId(10);
        candidateA.setUserId(userA);

        candidateB = new Candidate();
        candidateB.setId(20);

        eduOfB = new EducationHistory();
        eduOfB.setId(200);
        eduOfB.setCandidate(candidateB);

        eduOfA = new EducationHistory();
        eduOfA.setId(100);
        eduOfA.setCandidate(candidateA);
    }

    @Test
    void delete_OtherCandidateRecord_ThrowsAccessDeniedAndKeepsRecord() {
        when(candidateRepository.findByUserId(userA)).thenReturn(Optional.of(candidateA));
        when(educationHistoryRepository.findById(200)).thenReturn(Optional.of(eduOfB));

        assertThrows(AccessDeniedException.class,
                () -> educationHistoryService.delete(userA, 200));

        verify(educationHistoryRepository, never()).deleteById(200);
    }

    @Test
    void delete_OwnRecord_Success() {
        when(candidateRepository.findByUserId(userA)).thenReturn(Optional.of(candidateA));
        when(educationHistoryRepository.findById(100)).thenReturn(Optional.of(eduOfA));

        educationHistoryService.delete(userA, 100);

        verify(educationHistoryRepository).deleteById(100);
    }
}
