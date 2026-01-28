package com.asish.try_portf.Service;

import com.asish.try_portf.Model.Project;
import com.asish.try_portf.Model.Skill;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PortfolioService {
    private List<Project> projects;
    private List<Skill> skills;

    public PortfolioService() {
        initializeProjects();
        initializeSkills();
    }
    private void initializeProjects() {
        projects = new ArrayList<>();

        projects.add(new Project(
                1L,
                "Student Performance Prediction",
                "Machine Learning regression model to predict student performance using various academic and demographic features.",
                "https://images.unsplash.com/photo-1509062522246-3755977927d7?w=800",
                "https://github.com/asishsamal/student-performance-prediction",
                new String[]{"Python", "Scikit-Learn", "Pandas", "Regression"},
                "Machine Learning"
        ));

        projects.add(new Project(
                2L,
                "BGMI Kill Prediction",
                "Predicting player kills in BGMI using CatBoost algorithm with feature engineering and model optimization.",
                "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=800",
                "https://github.com/asishsamal/bgmi-kill-prediction",
                new String[]{"Python", "CatBoost", "Machine Learning", "Feature Engineering"},
                "Machine Learning"
        ));

        projects.add(new Project(
                3L,
                "NLP Text Summarization",
                "Natural Language Processing project for automatic text summarization with GitHub deployment.",
                "https://images.unsplash.com/photo-1455390582262-044cdead277a?w=800",
                "https://github.com/asishsamal/text-summarization-nlp",
                new String[]{"Python", "NLP", "Transformers", "Flask", "GitHub"},
                "Machine Learning"
        ));

        projects.add(new Project(
                4L,
                "AWS SageMaker ML Pipeline",
                "End-to-end machine learning project deployed on AWS SageMaker with Azure integration.",
                "https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800",
                "https://github.com/asishsamal/aws-ml-pipeline",
                new String[]{"Python", "AWS SageMaker", "Azure", "MLOps", "Docker"},
                "Data Science"
        ));

        projects.add(new Project(
                5L,
                "PDF Question Answering LLM System",
                "RAG-based system using Langchain, Cassandra, Astra DB, and vector databases for intelligent document Q&A.",
                "https://images.unsplash.com/photo-1677442136019-21780ecad995?w=800",
                "https://github.com/asishsamal/pdf-qa-llm",
                new String[]{"Python", "Langchain", "LLM", "Vector DB", "Cassandra"},
                "Machine Learning"
        ));

        projects.add(new Project(
                6L,
                "Resume ATS with Gemini Pro Vision",
                "Application Tracking System using Google Gemini Pro Vision LLM for resume analysis and matching.",
                "https://images.unsplash.com/photo-1586281380349-632531db7ed4?w=800",
                "https://github.com/asishsamal/resume-ats-gemini",
                new String[]{"Python", "Google Gemini", "LLM", "Vision AI", "Streamlit"},
                "Machine Learning"
        ));
    }
    private void initializeSkills() {
        skills = new ArrayList<>();

        // Programming Languages
        skills.add(new Skill(1L, "Python", 90, "Backend", "🐍"));
        skills.add(new Skill(2L, "Java", 85, "Backend", "☕"));
        skills.add(new Skill(3L, "C/C++", 80, "Backend", "⚙️"));
        skills.add(new Skill(4L, "SQL", 85, "Database", "🗄️"));

        // Data Science & ML
        skills.add(new Skill(5L, "Machine Learning", 90, "Data Science", "🤖"));
        skills.add(new Skill(6L, "NLP", 85, "Data Science", "📝"));
        skills.add(new Skill(7L, "TensorFlow", 80, "Data Science", "🧠"));
        skills.add(new Skill(8L, "PyTorch", 78, "Data Science", "🔥"));
        skills.add(new Skill(9L, "Scikit-Learn", 88, "Data Science", "📊"));
        skills.add(new Skill(10L, "Pandas", 90, "Data Science", "🐼"));
        skills.add(new Skill(11L, "NumPy", 88, "Data Science", "🔢"));
        skills.add(new Skill(12L, "OpenCV", 75, "Data Science", "👁️"));

        // Web Development
        skills.add(new Skill(13L, "Spring Boot", 85, "Backend", "🍃"));
        skills.add(new Skill(14L, "Flask", 80, "Backend", "🌶️"));
        skills.add(new Skill(15L, "HTML/CSS", 85, "Frontend", "🎨"));

        // Databases
        skills.add(new Skill(16L, "MongoDB", 80, "Database", "🍃"));
        skills.add(new Skill(17L, "MySQL", 82, "Database", "🐬"));
        skills.add(new Skill(18L, "SQLite", 85, "Database", "💾"));

        // Tools & Platforms
        skills.add(new Skill(19L, "Power BI", 85, "DevOps", "📊"));
        skills.add(new Skill(20L, "Tableau", 80, "DevOps", "📈"));
        skills.add(new Skill(21L, "Git", 88, "DevOps", "🔀"));
        skills.add(new Skill(22L, "AWS", 75, "DevOps", "☁️"));
        skills.add(new Skill(23L, "Docker", 70, "DevOps", "🐳"));

        // Electronics (Core)
        skills.add(new Skill(24L, "VLSI Design", 82, "Backend", "💻"));
        skills.add(new Skill(25L, "Verilog/VHDL", 80, "Backend", "⚡"));
        skills.add(new Skill(26L, "Arduino/IoT", 85, "Backend", "🔌"));
    }



    public List<Project> getAllProjects() {
        return new ArrayList<>(projects);
    }

    public List<Project> getProjectsByCategory(String category) {
        return projects.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    public Project getProjectById(Long id) {
        return projects.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Skill> getAllSkills() {
        return new ArrayList<>(skills);
    }

    public List<Skill> getSkillsByCategory(String category) {
        return skills.stream()
                .filter(s -> s.getCategory().equalsIgnoreCase(category))
                .toList();
    }
}


