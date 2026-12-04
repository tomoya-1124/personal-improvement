# 社員ID検索の例外処理を確認

> 社員id検索の設計要件について、例外処理の記載を追加したので確認してほしい

<details><summary>1 previous message</summary>

> 社員ID検索の設計書を探し、追記された例外処理が検索フローや既存の要件と整合しているか確認します。
</details>

追記された例外処理の流れは妥当です。`InputMismatchException` が発生したら案内を表示し、`Scanner.next()` で不正なトークンを1つ消費して、社員IDの入力に戻る設計です。連続して入力を間違えた場合もテスト仕様に含まれています。[Q15の変更設計](/C:/Users/user/Documents/personal-improvement/20261202/java_practice/EmployeeManagement/03_detailed_design_model_answer.md:24)

### 設計書で確認したい点

- **Q14の検索結果表示が、手元の実装と異なります。** 設計書では検索メソッドが `true` / `false` を返しますが、手元では `void` で、未登録の場合も `Main` が「社員情報を表示しました。」と出力します。Q15は「Q14と同じ結果」を前提にしているため、実装時にどちらの表示仕様を採用するか明記すると迷いません。設計書が参照するコミット `3f62199` は確認できていません。[Q14の検索結果](/C:/Users/user/Documents/personal-improvement/20261202/java_practice/EmployeeManagement/03_detailed_design_model_answer.md:15) · [Main.java](/C:/Users/user/Documents/personal-improvement/20261202/java_practice/EmployeeManagement/Main.java:86) · [EmployeeService.java](/C:/Users/user/Documents/personal-improvement/20261202/java_practice/EmployeeManagement/EmployeeService.java:53)
- **`int` の範囲外も入力ミスの対象です。** `2147483648` のように数字だけでも、`nextInt()` では `InputMismatchException` が発生します。フロー図の「整数として読み取れる？」を「`int` として読み取れる？」にすると条件が明確になります。範囲外の値を入れたあと、登録済みIDで検索できるケースもテスト仕様に加えられます。[フロー図](/C:/Users/user/Documents/personal-improvement/20261202/java_practice/EmployeeManagement/03_detailed_design_model_answer.md:31)

> 例外処理について最新のコミットでテストケースのドキュメントを追加したので確認してほしい

<details><summary>1 previous message</summary>

> 最新コミットのテストケースを探し、入力例と期待結果が例外処理の設計に合っているか確認します。
</details>

最新コミット `72f55a0` のテスト仕様書を確認しました。登録済みID、未登録ID、誤入力からの復帰という3つのケースで、基本の動作を押さえています。実施前に、次の3点を直すと合否を判断しやすくなります。[テスト仕様書](/C:/Users/user/Documents/personal-improvement/20261204/java_practice/EmployeeManagement/docs/04_test_specification.md:1)

1. **登録済みIDの準備手順を書く。** 現行コードは社員を1人登録するとID `1` を割り当てます。「新規起動後、メニュー `2` で社員を1人登録し、メニュー `3` を選ぶ」と書き、ケース①と③の `101` を `1` にすると再現できます。[Main.java](/C:/Users/user/Documents/personal-improvement/20261204/java_practice/EmployeeManagement/src/Main.java:57)
2. **未登録時の期待結果を実装に合わせる。** `999` を入力すると「社員ID 999 は登録されていません。」と表示してメニューに戻ります。詳細設計でも、未登録IDは検索結果、`abc` は入力時の例外として書き分けると、処理の違いが明確になります。[EmployeeService.java](/C:/Users/user/Documents/personal-improvement/20261204/java_practice/EmployeeManagement/src/EmployeeService.java:53) · [詳細設計書](/C:/Users/user/Documents/personal-improvement/20261204/java_practice/EmployeeManagement/docs/03_detailed_design.md:13)
3. **連続した誤入力を1ケース加える。** `abc` → `2147483648` → `1` と入力し、最初の2入力で案内が各1回表示され、その場で再入力できること、最後に社員情報が表示されてメニューに戻ることを期待結果にします。これで、再入力の繰り返しと `int` の範囲外を一緒に確認できます。

現行の `Main` には再入力処理がまだないため、ケース③は実装後に確認する期待結果です。今回は文書とコードを照合しました。[Main.java](/C:/Users/user/Documents/personal-improvement/20261204/java_practice/EmployeeManagement/src/Main.java:86)
