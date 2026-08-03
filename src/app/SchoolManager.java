package randomCode.school.src.app;

import randomCode.school.src.domain.Student;

public class SchoolManager {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Lucas Almeida", 17, 'M', "3rd Year A", new int[]{21, 22, 23, 24}),
                new Student("Maria Santos", 17, 'F', "3rd Year A", new int[]{24, 23, 24, 25}),
                new Student("João Oliveira", 18, 'M', "3rd Year A", new int[]{19, 18, 20, 21}),
                new Student("Ana Ferreira", 17, 'F', "3rd Year A", new int[]{25, 24, 25, 25}),
                new Student("Pedro Costa", 18, 'M', "3rd Year A", new int[]{10, 12, 14, 15}),
                new Student("Beatriz Lima", 17, 'F', "3rd Year A", new int[]{22, 21, 23, 24}),
                new Student("Gabriel Souza", 18, 'M', "3rd Year A", new int[]{16, 17, 18, 19}),
                new Student("Júlia Martins", 17, 'F', "3rd Year A", new int[]{23, 22, 24, 24}),
                new Student("Rafael Pereira", 18, 'M', "3rd Year A", new int[]{8, 10, 12, 13}),
                new Student("Larissa Gomes", 17, 'F', "3rd Year A", new int[]{20, 21, 20, 22}),
                new Student("Matheus Ribeiro", 18, 'M', "3rd Year A", new int[]{18, 19, 20, 21}),
                new Student("Camila Carvalho", 17, 'F', "3rd Year A", new int[]{24, 24, 25, 25}),
                new Student("Felipe Rocha", 18, 'M', "3rd Year A", new int[]{5, 8, 10, 12}),
                new Student("Isabela Barros", 17, 'F', "3rd Year A", new int[]{22, 22, 21, 23}),
                new Student("Bruno Azevedo", 18, 'M', "3rd Year A", new int[]{14, 15, 16, 18}),
                new Student("Vitória Melo", 17, 'F', "3rd Year A", new int[]{25, 25, 25, 25}),
                new Student("Henrique Teixeira", 18, 'M', "3rd Year A", new int[]{17, 18, 19, 20}),
                new Student("Sophia Moreira", 17, 'F', "3rd Year A", new int[]{23, 24, 23, 24}),
                new Student("Gustavo Nunes", 18, 'M', "3rd Year A", new int[]{9, 11, 12, 14}),
                new Student("Manuela Freitas", 17, 'F', "3rd Year A", new int[]{22, 23, 22, 23}),
                new Student("Eduardo Batista", 18, 'M', "3rd Year A", new int[]{4, 6, 8, 10}),
                new Student("Laura Duarte", 17, 'F', "3rd Year A", new int[]{23, 23, 24, 25}),
                new Student("Thiago Campos", 18, 'M', "3rd Year A", new int[]{18, 17, 19, 20}),
                new Student("Amanda Cardoso", 17, 'F', "3rd Year A", new int[]{20, 21, 22, 23}),
                new Student("Caio Vieira", 18, 'M', "3rd Year A", new int[]{13, 15, 16, 17}),
                new Student("Yasmin Moraes", 17, 'F', "3rd Year A", new int[]{24, 24, 25, 25}),
                new Student("Leonardo Farias", 18, 'M', "3rd Year A", new int[]{7, 9, 11, 13}),
                new Student("Nicole Rezende", 17, 'F', "3rd Year A", new int[]{21, 22, 22, 23}),
                new Student("Vinícius Andrade", 18, 'M', "3rd Year A", new int[]{15, 16, 17, 18}),
                new Student("Helena Lopes", 17, 'F', "3rd Year A", new int[]{25, 25, 25, 25})
        };

        for (Student student : students) {
            System.out.println(student);
            student.printResult();
            System.out.println();
        }
    }
}
