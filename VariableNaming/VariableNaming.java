// ⚠️ 注意: アカデミー生に配布する際は、ブロックコメントを全て削除します

// 問2.以下の不適切な変数名を修正してください。
public class VariableNaming {

  public void calculateNumbers() {
    /*
     * ❌ アンチパターン1: キャメルケースになっていない
     * ✅ 模範回答: firstNumber, secondNumber
     */
    int first_number = 10;
    int Second_Number = 20;

    /*
     * ❌ アンチパターン2: 意味のない変数名
     * ✅ 模範回答: price, quantity (または具体的な意味を持つ名前)
     */
    int a = 5;
    int x = 3;

    /*
     * ❌ アンチパターン3: 予約語を使用している
     * ✅ 模範回答: resultValue
     */
    int return = 100;

    // 計算
    int total_result = first_number + Second_Number;
    int sum = a + x + return;

    System.out.println(total_result);
    System.out.println(sum);
  }
}
