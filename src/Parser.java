public class Parser {
    public static String infixToPostfix(String exp){
        int i=exp.length()-1;
        int j=0;
        while (i>=0){
            if (exp.charAt(i)=='^'){
                j=i-2;
                if (j>0 && exp.charAt(j)==')'){
                    j--;
                    int a=0;
                    while (j>0){
                        if (a==0 && exp.charAt(j)=='('){
                            break;
                        }
                        if (exp.charAt(j)==')'){
                            a++;
                        }
                        if (exp.charAt(j)=='('){
                            a--;
                        }
                        j--;
                    }
                    exp=exp.substring(0, j)+"("+exp.substring(j);
                } else {
                    while (j>0 && (exp.charAt(j) != ' ')){
                        j--;
                    }
                    if (exp.charAt(j)!=' '){
                        exp="("+exp;

                    } else {
                        exp=exp.substring(0, j+1)+"("+exp.substring(j+1);
                    }
                }
                i++;
                j=i+2;
                if (j<exp.length()-1 && exp.charAt(j)=='('){
                    j++;
                    int a=0;
                    while (j<exp.length()-1){
                        if (a==0 && exp.charAt(j)==')'){
                            break;
                        } else if (exp.charAt(j)=='('){
                            a++;
                        } else if (exp.charAt(j)==')'){
                            a--;
                        }
                        j++;
                    }
                    exp=exp.substring(0,j)+")"+exp.substring(j);
                } else {
                    while (j<exp.length()-1 && (exp.charAt(j) != ' ')){
                        j++;
                    }
                    if (exp.charAt(j)!=' '){
                        exp=exp+")";
                    } else {
                        exp=exp.substring(0, j+1)+")"+exp.substring(j+1);
                    }
                }

            }
            i--;
        }
        return exp;
    }

}
