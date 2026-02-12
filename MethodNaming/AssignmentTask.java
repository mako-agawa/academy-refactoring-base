// ⚠️ 注意: アカデミー生に配布する際は、ブロックコメントを全て削除します

// 問1.以下の不適切なメソッド名を修正してください。
public class AssignmentTask {

  /*
   * ❌ アンチパターン1: 動詞がないメソッド名
   * ✅ 模範回答: printUserMessage
   */
  public void userMessage(User user) {
    System.out.println("Hello, " + user.getName());
  }

  /*
   * ❌ アンチパターン2: めちゃくちゃ長い
   * ✅ 模範回答: printGreeting
   */
  public void getUserMessageAndPrintItToTheConsoleWithHelloPrefixAndUserName(User user) {
    System.out.println("Hello, " + user.getName());
  }

  /*
   * ❌ アンチパターン3: 意味のないメソッド名
   * ✅ 模範回答: printUserName
   */
  public void process(User user) {
    System.out.println(user.getName());
  }

  /*
   * ❌ アンチパターン4: アクセサにget/setを使っていない
   * ✅ 模範回答: getUserName
   */
  public String userName(User user) {
    return user.getName();
  }

  /*
   * ❌ アンチパターン5: スネークケースを使っている
   * ✅ 模範回答: printUserInfo
   */
  public void print_user_info(User user) {
    System.out.println(user.getName());
  }

  /*
   * ❌ アンチパターン6: 予約語を使用している
   * ✅ 模範回答: createUser
   */
  public User new(String name) {
    return new User(name);
  }

  /*
   * ❌ アンチパターン7: boolean返すメソッドにis/hasを使わない
   * ✅ 模範回答: isActive
   */
  public boolean active(User user) {
    return user.isActive();
  }

}