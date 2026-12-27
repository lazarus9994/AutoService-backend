package bg.autoservice.service;


import bg.autoservice.repository.ConditionNoteRepository;
import org.springframework.stereotype.Service;

@Service
public class ConditionNoteService {

    private final ConditionNoteRepository conditionNoteRepository;

    public ConditionNoteService(ConditionNoteRepository conditionNoteRepository) {
        this.conditionNoteRepository = conditionNoteRepository;
    }
}
