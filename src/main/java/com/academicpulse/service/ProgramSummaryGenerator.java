package com.academicpulse.service;

import org.springframework.stereotype.Service;

@Service
public class ProgramSummaryGenerator {

    public String generateSummary(String program) {
        String lowerProgram = program != null ? program.toLowerCase() : "";
        
        if (lowerProgram.contains("computer science") || lowerProgram.contains("software") || lowerProgram.contains("it")) {
            return "Over the next four years, you will dive deep into algorithms, data structures, and modern software development. Expect challenging nights debugging code, but remember that every error solved is a step closer to mastering technology. The tech industry awaits your innovation!";
        } else if (lowerProgram.contains("engineering")) {
            return "Engineering is the application of science to solve real-world problems. Throughout this program, you will tackle complex mathematical models, hands-on labs, and intense design projects. It will demand rigor, but you are building the foundation to construct the future.";
        } else if (lowerProgram.contains("medicine") || lowerProgram.contains("nursing") || lowerProgram.contains("health")) {
            return "You have chosen a path of immense responsibility and profound impact. The coming years will be rigorous, requiring vast memorization and clinical precision. When the studying gets tough, remember the lives you will eventually save and improve.";
        } else if (lowerProgram.contains("business") || lowerProgram.contains("finance") || lowerProgram.contains("accounting")) {
            return "Your journey will teach you the language of the corporate world. From financial modeling to organizational behavior, you will learn how value is created and sustained. Stay sharp, network actively, and you will emerge as a strong leader in the business ecosystem.";
        } else if (lowerProgram.contains("law")) {
            return "The study of law is the study of societal structure and justice. You will read extensively, debate passionately, and learn to think critically. Embrace the heavy reading load; it is forging a brilliant analytical mind.";
        } else if (lowerProgram.contains("art") || lowerProgram.contains("design")) {
            return "You are stepping into a world where creativity meets technique. The coming years will challenge you to express your vision while mastering the tools of your trade. Let your imagination run free and build a portfolio that speaks for itself.";
        }
        
        // Default motivational summary
        return "Over the next four years, your program will challenge you to think differently, work harder, and grow immensely. There will be late nights and tough exams, but this journey is designed to forge you into an expert in your field. Stay focused, be consistent, and your graduation day will be a testament to your resilience.";
    }
}
