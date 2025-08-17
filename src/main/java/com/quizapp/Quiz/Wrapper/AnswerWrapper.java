package com.quizapp.Quiz.Wrapper;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AnswerWrapper {
    private int id;
    private String response;
}
