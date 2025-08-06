package com.personalitychecker.service;

import com.personalitychecker.model.PersonalityResult;
import com.personalitychecker.model.Question;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class QuizService {

    public List<Question> getQuestions() {
        return Arrays.asList(
                // E/I (1–5)
                new Question(1, "How do you usually spend your weekends?",
                        Arrays.asList("Reading alone", "Hanging out with friends", "Watching movies solo", "Going to events")),
                new Question(2, "At a party, you're most likely to:",
                        Arrays.asList("Stay near snacks quietly", "Mingle with everyone", "Talk to one close friend", "Dance!")),
                new Question(3, "After a long day, you recharge by:",
                        Arrays.asList("Alone time", "Talking to someone", "Listening to music alone", "Being around others")),
                new Question(4, "Your ideal vacation is:",
                        Arrays.asList("Solo cabin in nature", "Group tour in a city", "Quiet beach escape", "Adventure with friends")),
                new Question(5, "In class or meetings, you prefer to:",
                        Arrays.asList("Listen quietly", "Speak your mind often", "Take notes silently", "Discuss with the group")),

                // S/N (6–10)
                new Question(6, "When learning something new, you prefer:",
                        Arrays.asList("Clear, practical examples", "Abstract concepts", "Step-by-step instruction", "Theoretical ideas first")),
                new Question(7, "You notice:",
                        Arrays.asList("Specific facts", "Trends and patterns", "What’s present", "What could be")),
                new Question(8, "You prefer information that is:",
                        Arrays.asList("Concrete", "Imagined", "Observed", "Inferred")),
                new Question(9, "You’re more drawn to:",
                        Arrays.asList("Reality", "Fantasy", "Facts", "Ideas")),
                new Question(10, "When explaining something, you use:",
                        Arrays.asList("Exact details", "Metaphors", "Examples", "Hypotheticals")),

                // T/F (11–15)
                new Question(11, "When making a decision, you rely on:",
                        Arrays.asList("Logic", "Empathy", "Analysis", "Feelings")),
                new Question(12, "You’re more motivated by:",
                        Arrays.asList("Success", "Purpose", "Achievement", "Connection")),
                new Question(13, "In arguments, you:",
                        Arrays.asList("Stick to logic", "Try to maintain peace", "Defend with facts", "Care about harmony")),
                new Question(14, "If a friend makes a mistake, you:",
                        Arrays.asList("Correct them directly", "Support them emotionally", "Offer practical advice", "Comfort them")),
                new Question(15, "Which best describes you:",
                        Arrays.asList("Objective", "Compassionate", "Rational", "Sensitive")),

                // J/P (16–20)
                new Question(16, "Your schedule is usually:",
                        Arrays.asList("Organized", "Flexible", "Planned", "Spontaneous")),
                new Question(17, "You like tasks to be:",
                        Arrays.asList("Completed early", "Started late", "Structured", "Open-ended")),
                new Question(18, "When traveling, you:",
                        Arrays.asList("Make an itinerary", "Go with the flow", "Plan ahead", "Decide as you go")),
                new Question(19, "Your decision-making style is:",
                        Arrays.asList("Definitive", "Adaptable", "Orderly", "Flexible")),
                new Question(20, "When facing deadlines:",
                        Arrays.asList("Start right away", "Work best under pressure", "Manage tasks on time", "Procrastinate creatively"))
        );
    }

    public String getPersonalityResult(List<Integer> answers) {
        int E = 0, I = 0;
        int S = 0, N = 0;
        int T = 0, F = 0;
        int J = 0, P = 0;

        for (int i = 0; i < answers.size(); i++) {
            int choice = answers.get(i);

            if (i < 5) { // E/I
                if (choice == 0 || choice == 2) I++; else E++;
            } else if (i < 10) { // S/N
                if (choice == 0 || choice == 2) S++; else N++;
            } else if (i < 15) { // T/F
                if (choice == 0 || choice == 2) T++; else F++;
            } else { // J/P
                if (choice == 0 || choice == 2) J++; else P++;
            }
        }

        return (E >= I ? "E" : "I") +
                (S >= N ? "S" : "N") +
                (T >= F ? "T" : "F") +
                (J >= P ? "J" : "P");
    }

    public PersonalityResult getFullPersonalityResult(List<Integer> answers) {
        String personality = getPersonalityResult(answers);

        System.out.println("MBTI result = " + personality);

        String description = getDescription(personality);

        return new PersonalityResult(personality, description, null);
    }

    private String getDescription(String personality) {
        StringBuilder description = new StringBuilder();

        if (personality.charAt(0) == 'E') {
            description.append("You are an extrovert kind personality – energized by social interaction, group activities, and the external world. ");
        } else {
            description.append("You are an introvert kind personality – energized by quiet time, reflection, and your internal thoughts. ");
        }

        if (personality.charAt(1) == 'S') {
            description.append("You tend to focus on facts, details, and practical information (Sensing). ");
        } else {
            description.append("You tend to focus on ideas, possibilities, and big-picture thinking (Intuition). ");
        }

        if (personality.charAt(2) == 'T') {
            description.append("You make decisions using logic, objective analysis, and fairness (Thinking). ");
        } else {
            description.append("You make decisions based on empathy, personal values, and harmony (Feeling). ");
        }

        if (personality.charAt(3) == 'J') {
            description.append("You prefer structure, planning, and clear decisions (Judging). ");
        } else {
            description.append("You prefer flexibility, spontaneity, and keeping options open (Perceiving). ");
        }

        switch (personality) {
            case "INTJ": description.append("You are a strategic thinker who loves planning and solving complex problems."); break;
            case "INTP": description.append("You are an innovative thinker, curious and always exploring new ideas."); break;
            case "ENTJ": description.append("You are a natural leader, confident and driven to achieve your goals."); break;
            case "ENTP": description.append("You are an energetic innovator and idea generator, always challenging the status quo."); break;
            case "INFJ": description.append("You are a thoughtful idealist with deep insight and compassion."); break;
            case "INFP": description.append("You are a caring and creative idealist with strong personal values."); break;
            case "ENFJ": description.append("You are a charismatic leader, empathetic and inspiring."); break;
            case "ENFP": description.append("You are enthusiastic, imaginative, and enjoy exploring possibilities."); break;
            case "ISTJ": description.append("You are responsible, organized, and value traditions."); break;
            case "ISFJ": description.append("You are nurturing, dependable, and attentive to others' needs."); break;
            case "ESTJ": description.append("You are practical, organized, and thrive in leadership roles."); break;
            case "ESFJ": description.append("You are warm-hearted, social, and highly conscientious."); break;
            case "ISTP": description.append("You are independent, logical, and enjoy hands-on problem solving."); break;
            case "ISFP": description.append("You are sensitive, artistic, and live in the present moment."); break;
            case "ESTP": description.append("You are energetic, action-oriented, and enjoy living on the edge."); break;
            case "ESFP": description.append("You are outgoing, spontaneous, and love to entertain."); break;
            default: description.append("Description not available for this personality type."); break;
        }

        return description.toString();
    }
}
