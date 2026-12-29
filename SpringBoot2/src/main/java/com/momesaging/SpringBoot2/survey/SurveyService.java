package com.momesaging.SpringBoot2.survey;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import org.springframework.stereotype.Service;
@Service
public class SurveyService {
	private static final List<Survey> surveys = new ArrayList<>();
	static {
		var question1 = new Question("Question1", "Most Popular Cloud Platform Today",
				List.of("AWS", "Azure", "Google Cloud", "Oracle Cloud"), "AWS");
		var question2 = new Question("Question2", "Fastest Growing Cloud Platform",
				List.of("AWS", "Azure", "Google Cloud", "Oracle Cloud"), "Google Cloud");
		var question3 = new Question("Question3", "Most Popular DevOps Tool",
				List.of("Kubernetes", "Docker", "Terraform", "Azure DevOps"), "Kubernetes");
		var question4 = new Question("Question4", "Most Popular DevOps Tool",
				List.of("Kubernetes", "Docker", "Terraform", "Azure DevOps"), "Kubernetes");
		List<Question> questions1 = new ArrayList<>(List.of(question1, question2));
		var survey1 = new Survey("Survey1", "My Favorite Survey", "Description of the Survey", questions1);
		surveys.add(survey1);
		List<Question> questions2 = new ArrayList<>(List.of(question2, question3));
		var survey2 = new Survey("Survey2", "My Favorite Survey2", "Description of the Survey", questions2);
		surveys.add(survey2);
		List<Question> questions3 = new ArrayList<>(List.of(question3, question4));
		var survey3 = new Survey("Survey3", "My Favorite Survey3", "Description of the Survey3", questions3);
		surveys.add(survey3);
	}
	public List<Survey> retrieveAllSurveys() {
		return surveys;
	}
	public Survey retrieveSurveyById(String surveyId) {
		Predicate<? super Survey> predicate = survey -> survey.getId().equalsIgnoreCase(surveyId);
		//return (Survey) surveys.stream().filter(survey -> survey.getId().equalsIgnoreCase(surveyId));
		Optional<Survey> optionalSurvey = surveys.stream().filter(predicate).findFirst();
        return optionalSurvey.orElse(null);
    }
	public List<Question> retrieveAllSurveyQuestions(String surveyId) {
		Survey survey = retrieveSurveyById(surveyId);

		if (survey == null)
			return null;

		return survey.getQuestions();
	}

	public Question retrieveSpecificSurveyQuestion(String surveyId, String questionId) {

		List<Question> surveyQuestions = retrieveAllSurveyQuestions(surveyId);

		if (surveyQuestions == null)
			return null;

		Optional<Question> optionalQuestion = surveyQuestions.stream()
				.filter(q -> q.getId().equalsIgnoreCase(questionId)).findFirst();

        return optionalQuestion.orElse(null);

    }

	public String addNewSurveyQuestion(String surveyId, Question question) {
		List<Question> questions = retrieveAllSurveyQuestions(surveyId);
		question.setId(generateRandomId());
		questions.add(question);
		return question.getId();
	}

	private String generateRandomId() {
		SecureRandom secureRandom = new SecureRandom();
		String randomId = new BigInteger(32, secureRandom).toString();
		return randomId;
	}

	public String deleteSurveyQuestion(String surveyId, String questionId) {

		List<Question> surveyQuestions = retrieveAllSurveyQuestions(surveyId);

		if (surveyQuestions == null)
			return null;
		

		Predicate<? super Question> predicate = q -> q.getId().equalsIgnoreCase(questionId);
		boolean removed = surveyQuestions.removeIf(predicate);
		
		if(!removed) return null;

		return questionId;
	}

	public void updateSurveyQuestion(String surveyId, String questionId, Question question) {
		List<Question> questions = retrieveAllSurveyQuestions(surveyId);
		questions.removeIf(q -> q.getId().equalsIgnoreCase(questionId));
		questions.add(question);
	}

}
