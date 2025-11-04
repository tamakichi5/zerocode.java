package curriculum_A;

public class Question1 {

	public static void main(String[] args) {
		// ① 各型の変数を宣言し、初期値を設定
	    byte byteNum = 0;
	    short shortNum = 0;
	    int intNum = 0;
	    long longNum = 0L;
	    float floatNum = 0.0f;
	    double doubleNum = 0.0;
	    char letter = ' ';          // 空白で初期化
	    String letters = "";        // 空文字で初期化
	    boolean isBoolean = false;

	    // ② 指定された値を代入
	    byteNum = 10;
	    shortNum = 100;
	    intNum = 1000;
	    longNum = 10000L;
	    floatNum = 9.5f;
	    doubleNum = 10.5;
	    letter = 'a';
	    letters = "ハロー";
	    isBoolean = true;

	    // 結果を表示
	    System.out.println("byteNum = " + byteNum);
	    System.out.println("shortNum = " + shortNum);
	    System.out.println("intNum = " + intNum);
	    System.out.println("longNum = " + longNum);
	    System.out.println("floatNum = " + floatNum);
	    System.out.println("doubleNum = " + doubleNum);
	    System.out.println("letter = " + letter);
	    System.out.println("letters = " + letters);
	    System.out.println("isBoolean = " + isBoolean);
	    
	 // ===== Q3 =====
	    // 11110（long + int + short + byte）を出力
	    System.out.println(longNum + intNum + shortNum + byteNum); // → 11110

	    // 20（byteNum + shortNum / 10）
	    System.out.println(byteNum + (shortNum / 10)); // → 20

	    // a ハロー true
	    System.out.println(letter + " " + letters + " " + isBoolean); // → a ハロー true

	    // 11130（全ての数字を足す）
	    double sumAll = byteNum + shortNum + intNum + longNum + floatNum + doubleNum;
	    System.out.println(sumAll); // → 11130.5（小数含む）

	    // 10000000000（小数点以外の数字を掛け算）
	    long multiplyAll = byteNum * shortNum * intNum * longNum;
	    System.out.println(multiplyAll); // → 10000000000000000 くらいになる（大きい値）

	    // 0.105（10.5 ÷ 100）
	    System.out.println(doubleNum / 100); // → 0.105

	    // -90（10 − 100）
	    System.out.println(byteNum - shortNum); // → -90


	    // ===== Q4 =====
	    String name = "山田太郎";
	    System.out.println("こんにちは、" + name + "さん！");


	    // ===== Q5 =====
	    int age = 25;
	    System.out.println("年齢: " + age + "歳");


	    // ===== Q6 =====
	    int num1 = 10;
	    int num2 = 5;
	    int sum = num1 + num2;
	    System.out.println("合計: " + sum); // → 15


	    // ===== Q7 =====
	    int score = 80;
	    score = score + 20; // または score += 20;
	    System.out.println("最終スコア: " + score); // → 100
	    
	 // ===== Q8 =====
	    double price = 99.99;
	    int intPrice = (int) price; // 小数点を切り捨ててintに変換
	    System.out.println("整数価格: " + intPrice); // → 整数価格: 99


	    // ===== Q9 =====
	    String numStr = "123";
	    int numValue = Integer.parseInt(numStr); // String → int に変換
	    System.out.println("変換後の値: " + (numValue + 10)); // → 変換後の値: 133


	    // ===== Q10 =====
	    int num = 50;
	    String numText = String.valueOf(num); // int → String に変換
	    System.out.println("得点: " + numText + "点"); // → 得点: 50点
	    
	 // ===== Q11 =====
	    int a = 10;
	    int b = 20;
	    boolean result = (a < b);  // aがbより小さいかどうか
	    System.out.println("a < b の結果: " + result); // → true


	    // ===== Q12 =====
	    int x = 15;
	    String message = (x >= 10) ? "OK" : "NG"; // 条件演算子（三項演算子）
	    System.out.println(message); // → OK


	    // ===== Q13 =====
	    String text = "私はJavaが好きです。Javaは楽しい！";
	    String newText = text.replace("Java", "Python"); // Java → Python に置き換え
	    System.out.println(newText);
	    // → 私はPythonが好きです。Pythonは楽しい！
		

	}

}
