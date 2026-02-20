import java.util.Scanner;
/**
 * Franklyn Okoro
 * C24494372
 */
public class Assignment1Quiz
{
    double points = 0;// Global variables
    double quizPoints = 0;
    double totalPoints = 0;
    /**
     * Constructor for objects of class Assignment1Quiz
     */
    public Assignment1Quiz()
    {

        System.out.print("\f");
        String response;
        Scanner scan = new Scanner(System.in);
        /** Display Quiz title */
        System.out.print("Football Trivia Quiz");
        /** Guidelines */
        System.out.print("\n\n\nAnswer all 4 questions ");

        do
        {
            /** Repeat the quiz until the user enters N to stop */
            points = 0;
            quizPoints = 0;
            //question1();
            points = question1("\n\nWho has the most BallonDors ","\nA:Messi B:Modric C:Neymar", "\nThe person played for FC Barcelona", "A", "\nHow many BallonDors does Messi have");
            quizPoints = quizPoints + points;
            //points = points + 3;
            //question2();
            points = question2("\n\npremier league player scored 4 goals in the first half","\nA:Mbappe B:Kane C:Cole Palmer","\nPlays for England","C","\nWhich team did Cole Palmer play for when he broke the record");
            //points = points + 3;
            quizPoints = quizPoints + points;
            points = question3("\n\nteam with most champions leagues","\nA:Inter Milan B:AC Milan C:Real Madrid","\nThey are a Spanish Club","C","\nReal Madrid total champions leagues?");
            //points = points + 3;
            quizPoints = quizPoints + points;
            //question3();
            points = question4("\nHow many players on a football pitch ","\nA:20 B:22 C:30","11x2","B");
            //points = points + 3;
            quizPoints = quizPoints + points;
            totalPoints = totalPoints + points;
            //question4();
            System.out.print("\n Your points in this round is " + points);
            /** Give the user an option to quit: Y or N */
            System.out.println("\n\nWould you like to continue: Y or N ");
            response = scan.nextLine();
        }while(!response.equalsIgnoreCase("N"));

        System.out.print("\nThank you for your time");
        /**Display a message adding up all the points they have attained */
        System.out.print("\nYour total points in all the rounds is " + totalPoints);

    }

    public double question1(String question, String possibleAnswers, String hints, String answer, String extraAction)
    {
        Scanner scan = new Scanner(System.in);
        String userAnswer;//local variable
        /** Display first question */
        System.out.println(question);
        /** Display three possible answers */
        System.out.print(possibleAnswers);
        /** Give the user an option to choose either A B C H or h */
        do
        {
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            userAnswer = scan.nextLine();
        }while(!userAnswer.equalsIgnoreCase("A") && !userAnswer.equalsIgnoreCase("B") && !userAnswer.equalsIgnoreCase("C")
        && !userAnswer.equalsIgnoreCase("H"));

        if(userAnswer.equalsIgnoreCase(answer) )
        {
            /** If user enters A in the scanner, add three points  */
            System.out.print("\n\nCorrect");
            points = points + 3;
            /** Adding a follow up question if they get it right with no hint */
            System.out.print("\nSince you got that right heres another follow up question");
            System.out.println(extraAction);
            userAnswer = scan.nextLine();
            if(userAnswer.charAt(0) == '8')
            {
                System.out.print("\n\nCorrect");
                points = points + 1;
            }
            else
            {
                System.out.print("\nUnlucky you could have got an extra point");
            }
        }
        else if(userAnswer.equalsIgnoreCase("H"))/** If user enters h or H, Display a hint*/
        {
            System.out.print(hints);//hint
            System.out.println("\nEnter A B or C");
            userAnswer = scan.nextLine();
            if(userAnswer.equalsIgnoreCase(answer))/** If they got the correct answer with a hint, add 0.5 points */
            {
                System.out.print("\n\nCorrect");
                points = points + 0.5;
            }
            else
            {
                System.out.print("\n\nIncorrect");/** Wrong answer is -1 point */
                points = points -1;
            }
        }else if(!userAnswer.equalsIgnoreCase(answer))/** Wrong answer is -1 point */
        {
            System.out.print("\n\nIncorrect");
            points = points -1;
        }
        else
        {
            /** If they typed anything other than A B C H or h, display an error message */
            System.out.print("\nERROR");
            System.out.println("\n\nChoose either A, B, C, H(hint), or h(also hint)");
            userAnswer = scan.nextLine();
        }

        System.out.print("\n\nYou have " + points + " points in total");
        return points;
    }

    public double question2(String question,String possibleAnswers, String hints, String answer, String extraAction )
    {
        Scanner scan = new Scanner(System.in);
        String userAnswer = " ";
        /** Display second question */
        System.out.println(question);
        /** Display three possible answers */
        System.out.print(possibleAnswers);

        /** Give the user an option to choose either A B C H or h */
        do
        {
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            userAnswer = scan.nextLine();
        }while(!userAnswer.equalsIgnoreCase("A") && !userAnswer.equalsIgnoreCase("B") && !userAnswer.equalsIgnoreCase("C")
        && !userAnswer.equalsIgnoreCase("H"));

        if(userAnswer.equalsIgnoreCase(answer) )
        {
            /** If user enters C in the scanner, add three points  */
            System.out.print("\n\nCorrect");
            points = points + 3;
            /** Adding a follow up question if they get it right with no hint */
            System.out.print("\nSince you got that right heres another follow up question");
            System.out.println(extraAction);
            userAnswer = scan.nextLine();
            if(userAnswer.equalsIgnoreCase("chelsea"))
            {
                System.out.print("\n\nCorrect");
                points = points + 1;
            }
            else
            {
                System.out.print("\nUnlucky you could have got an extra point");
            }
        }
        else if(userAnswer.equalsIgnoreCase("H"))/** If user enters h or H, Display a hint*/
        {
            System.out.print(hints);//hint
            System.out.println("\nEnter A B or C");
            userAnswer = scan.nextLine();
            if(userAnswer.equalsIgnoreCase(answer))/** If they got the correct answer with a hint, add 0.5 points */
            {
                System.out.print("\n\nCorrect");
                points = points + 0.5;
            }
            else
            {
                System.out.print("\n\nIncorrect");/** Wrong answer is -1 point */
                points = points  -1;
            }
        }else if(!userAnswer.equalsIgnoreCase(answer))/** Wrong answer is -1 point */
        {
            System.out.print("\n\nIncorrect");
            points  = points  -1;
        }
        else
        {
            /** If they typed anything other than A B C H or h, display an error message */
            System.out.print("ERROR");
            System.out.println("\n\nChoose either A, B, C, H(hint), or h(also hint)");
            userAnswer = scan.nextLine();
        }

        System.out.print("\n\nYou have " + points  + " points in total");
        return points;

    }

    public double question3(String question,String possibleAnswers, String hints, String answer, String extraAction)
    {
        Scanner scan = new Scanner(System.in);
        String userAnswer;//local variable
        /** Display third question */
        System.out.println(question);
        /** Display three possible answers */
        System.out.print(possibleAnswers);
        /** Give the user an option to choose either A B C H or h */
        do
        {
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            userAnswer = scan.nextLine();
        }while(!userAnswer.equalsIgnoreCase("A") && !userAnswer.equalsIgnoreCase("B") && !userAnswer.equalsIgnoreCase("C")
        && !userAnswer.equalsIgnoreCase("H"));

        if(userAnswer.equalsIgnoreCase(answer))
        {
            /** If user enters C in the scanner, add three points  */
            System.out.print("\n\nCorrect");
            points = points + 3;
            /** Adding a follow up question if they get it right with no hint */
            System.out.print("\nSince you got that right heres another follow up question");
            System.out.println(extraAction);
            userAnswer = scan.nextLine();
            if(userAnswer.equals("14"))
            {
                System.out.print("\n\nCorrect");
                points = points + 1;
            }
            else
            {
                System.out.print("\nUnlucky you could have got an extra point");
            }
        }
        else if(userAnswer.equalsIgnoreCase("H"))/** If user enters h or H, Display a hint*/
        {
            System.out.print(hints);//hint
            System.out.println("\nEnter A B or C");
            userAnswer = scan.nextLine();
            if(userAnswer.equalsIgnoreCase(answer))/** If they got the correct answer with a hint, add 0.5 points */
            {
                System.out.print("\n\nCorrect");
                points = points  + 0.5;
            }
            else
            {
                System.out.print("\n\nIncorrect");/** Wrong answer is -1 point */
                points  = points -1;
            }
        }else if(!userAnswer.equalsIgnoreCase(answer))/** Wrong answer is -1 point */
        {
            System.out.print("\n\nIncorrect");
            points = points -1;
        }
        else
        {
            /** If they typed anything other than A B C H or h, display an error message */
            System.out.print("ERROR");
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            userAnswer = scan.nextLine();
        }

        System.out.print("\n\nYou have " + points + " points in total");
        return points;

    }

    public double question4(String question,String possibleAnswers, String hints, String answer)
    {
        Scanner scan = new Scanner(System.in);
        String userAnswer;//local variable
        /** Display fourth question */
        System.out.println(question);
        /** Display three possible answers */
        System.out.print(possibleAnswers);
        /** Give the user an option to choose either A B C H or h */
        do
        {
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            userAnswer = scan.nextLine();
        }while(!userAnswer.equalsIgnoreCase("A") && !userAnswer.equalsIgnoreCase("B") && !userAnswer.equalsIgnoreCase("C")
        && !userAnswer.equalsIgnoreCase("H"));

        if(userAnswer.equalsIgnoreCase(answer))
        {
            /** If user enters C in the scanner, add three points  */
            System.out.print("\n\nCorrect");
            points  = points  + 3;
        }
        else if(userAnswer.equalsIgnoreCase("H"))/** If user enters h or H, Display a hint*/
        {
            System.out.print(hints);//hint
            System.out.println("\nEnter A B or C");
            userAnswer = scan.nextLine();
            if(userAnswer.equalsIgnoreCase(answer))/** If they got the correct answer with a hint, add 0.5 points */
            {
                System.out.print("\n\nCorrect");
                points  = points  + 0.5;
            }
            else
            {
                System.out.print("\n\nIncorrect");/** Wrong answer is -1 point */
                points = points -1;
            }
        }else if(!userAnswer.equalsIgnoreCase(answer))/** Wrong answer is -1 point */
        {
            System.out.print("\n\nIncorrect");
            points = points -1;
        }
        else
        {
            /** If they typed anything other than A B C H or h, display an error message */
            System.out.print("ERROR");
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            userAnswer = scan.nextLine();
        }

        System.out.print("\n\n\nYou have " + points + " points in total");
        return points;
    }

    public void question1()
    {
        Scanner scan = new Scanner(System.in);
        String answer;//local variable
        /** Display first question */
        System.out.println("\n\nWho has the most BallonDors ");
        /** Display three possible answers */
        System.out.print("\nA:Messi B:Modric C:Neymar");
        /** Give the user an option to choose either A B C H or h */
        do
        {
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            answer = scan.nextLine();
        }while(!answer.equalsIgnoreCase("A") && !answer.equalsIgnoreCase("B") && !answer.equalsIgnoreCase("C")
        && !answer.equalsIgnoreCase("H"));

        if(answer.equalsIgnoreCase("A") )
        {
            /** If user enters A in the scanner, add three points  */
            System.out.print("\n\nCorrect");
            points = points + 3;
            /** Adding a follow up question if they get it right with no hint */
            System.out.print("\nSince you got that right heres another follow up question");
            System.out.println("\nHow many BallonDors does Messi have");
            answer = scan.nextLine();
            if(answer.charAt(0) == '8')
            {
                System.out.print("\n\nCorrect");
                points = points + 1;
            }
            else
            {
                System.out.print("\nUnlucky you could have got an extra point");
            }
        }
        else if(answer.equalsIgnoreCase("H"))/** If user enters h or H, Display a hint*/
        {
            System.out.print("\nThe person played for FC Barcelona");//hint
            System.out.println("\nEnter A B or C");
            answer = scan.nextLine();
            if(answer.equalsIgnoreCase("A"))/** If they got the correct answer with a hint, add 0.5 points */
            {
                System.out.print("\n\nCorrect");
                points = points + 0.5;
            }
            else
            {
                System.out.print("\n\nIncorrect");/** Wrong answer is -1 point */
                points = points -1;
            }
        }else if(answer.equalsIgnoreCase("B") || answer.equalsIgnoreCase("C"))/** Wrong answer is -1 point */
        {
            System.out.print("\n\nIncorrect");
            points = points -1;
        }
        else
        {
            /** If they typed anything other than A B C H or h, display an error message */
            System.out.print("\nERROR");
            System.out.println("\n\nChoose either A, B, C, H(hint), or h(also hint)");
            answer = scan.nextLine();
        }

        System.out.print("\n\nYou have " + points + " points in total");

    }

    public void question2()
    {
        Scanner scan = new Scanner(System.in);
        String answer = " ";
        /** Display second question */
        System.out.println("\n\nWho was the first person in the premier league to score 4 goals in the first half ");
        /** Display three possible answers */
        System.out.print("\nA:Mbappe B:Kane C:Cole Palmer");

        /** Give the user an option to choose either A B C H or h */
        do
        {
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            answer = scan.nextLine();
        }while(!answer.equalsIgnoreCase("A") && !answer.equalsIgnoreCase("B") && !answer.equalsIgnoreCase("C")
        && !answer.equalsIgnoreCase("H"));

        if(answer.equalsIgnoreCase("C") )
        {
            /** If user enters C in the scanner, add three points  */
            System.out.print("\n\nCorrect");
            points = points + 3;
            /** Adding a follow up question if they get it right with no hint */
            System.out.print("\nSince you got that right heres another follow up question");
            System.out.println("\nWhich team did Cole Palmer play for when he broke the record");
            answer = scan.nextLine();
            if(answer.equalsIgnoreCase("chelsea"))
            {
                System.out.print("\n\nCorrect");
                points = points + 1;
            }
            else
            {
                System.out.print("\nUnlucky you could have got an extra point");
            }
        }
        else if(answer.equalsIgnoreCase("H"))/** If user enters h or H, Display a hint*/
        {
            System.out.print("\nThis happened this year");//hint
            System.out.println("\nEnter A B or C");
            answer = scan.nextLine();
            if(answer.equalsIgnoreCase("C"))/** If they got the correct answer with a hint, add 0.5 points */
            {
                System.out.print("\n\nCorrect");
                points = points + 0.5;
            }
            else
            {
                System.out.print("\n\nIncorrect");/** Wrong answer is -1 point */
                points = points  -1;
            }
        }else if(answer.equalsIgnoreCase("A") || answer.equalsIgnoreCase("B"))/** Wrong answer is -1 point */
        {
            System.out.print("\n\nIncorrect");
            points  = points  -1;
        }
        else
        {
            /** If they typed anything other than A B C H or h, display an error message */
            System.out.print("ERROR");
            System.out.println("\n\nChoose either A, B, C, H(hint), or h(also hint)");
            answer = scan.nextLine();
        }

        System.out.print("\n\nYou have " + points  + " points in total");

    }

    public void question3()
    {
        Scanner scan = new Scanner(System.in);
        String answer;//local variable
        /** Display third question */
        System.out.println("\n\nWhich team has the most champions league trophies ");
        /** Display three possible answers */
        System.out.print("\nA:Inter Milan B:AC Milan C:Real Madrid");
        /** Give the user an option to choose either A B C H or h */
        do
        {
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            answer = scan.nextLine();
        }while(!answer.equalsIgnoreCase("A") && !answer.equalsIgnoreCase("B") && !answer.equalsIgnoreCase("C")
        && !answer.equalsIgnoreCase("H"));

        if(answer.equalsIgnoreCase("C"))
        {
            /** If user enters C in the scanner, add three points  */
            System.out.print("\n\nCorrect");
            points = points + 3;
            /** Adding a follow up question if they get it right with no hint */
            System.out.print("\nSince you got that right heres another follow up question");
            System.out.println("\nHow many Champions leagues does Real Madrid have?");
            answer = scan.nextLine();
            if(answer.equals("14"))
            {
                System.out.print("\n\nCorrect");
                points = points + 1;
            }
            else
            {
                System.out.print("\nUnlucky you could have got an extra point");
            }
        }
        else if(answer.equalsIgnoreCase("H"))/** If user enters h or H, Display a hint*/
        {
            System.out.print("\nThey are a Spanish Club");//hint
            System.out.println("\nEnter A B or C");
            answer = scan.nextLine();
            if(answer.equalsIgnoreCase("C"))/** If they got the correct answer with a hint, add 0.5 points */
            {
                System.out.print("\n\nCorrect");
                points = points  + 0.5;
            }
            else
            {
                System.out.print("\n\nIncorrect");/** Wrong answer is -1 point */
                points  = points -1;
            }
        }else if(answer.equalsIgnoreCase("A") || answer.equalsIgnoreCase("B"))/** Wrong answer is -1 point */
        {
            System.out.print("\n\nIncorrect");
            points = points -1;
        }
        else
        {
            /** If they typed anything other than A B C H or h, display an error message */
            System.out.print("ERROR");
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            answer = scan.nextLine();
        }

        System.out.print("\n\nYou have " + points + " points in total");

    }

    public void question4()
    {
        Scanner scan = new Scanner(System.in);
        String answer;//local variable
        /** Display fourth question */
        System.out.println("\nHow many players are on a football pitch ");
        /** Display three possible answers */
        System.out.print("\nA:20 B:22 C:30");
        /** Give the user an option to choose either A B C H or h */
        do
        {
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            answer = scan.nextLine();
        }while(!answer.equalsIgnoreCase("A") && !answer.equalsIgnoreCase("B") && !answer.equalsIgnoreCase("C")
        && !answer.equalsIgnoreCase("H"));

        if(answer.equalsIgnoreCase("B"))
        {
            /** If user enters C in the scanner, add three points  */
            System.out.print("\n\nCorrect");
            points  = points  + 3;
        }
        else if(answer.equalsIgnoreCase("H"))/** If user enters h or H, Display a hint*/
        {
            System.out.print("11x2");//hint
            System.out.println("\nEnter A B or C");
            answer = scan.nextLine();
            if(answer.equalsIgnoreCase("B"))/** If they got the correct answer with a hint, add 0.5 points */
            {
                System.out.print("\n\nCorrect");
                points  = points  + 0.5;
            }
            else
            {
                System.out.print("\n\nIncorrect");/** Wrong answer is -1 point */
                points = points -1;
            }
        }else if(answer.equalsIgnoreCase("A") || answer.equalsIgnoreCase("C"))/** Wrong answer is -1 point */
        {
            System.out.print("\n\nIncorrect");
            points = points -1;
        }
        else
        {
            /** If they typed anything other than A B C H or h, display an error message */
            System.out.print("ERROR");
            System.out.println("\nChoose either A, B, C, H(hint), or h(also hint)");
            answer = scan.nextLine();
        }

        System.out.print("\n\n\nYou have " + points + " points in total");

    }

    public static void main(String [] args)
    {
        new Assignment1Quiz();
    }
}
