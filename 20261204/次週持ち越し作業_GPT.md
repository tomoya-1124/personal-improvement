# Q15 社員ID検索の例外処理 — 次週持ち越し

## ゴール

メニュー `3` で社員IDを `int` として読み取れない場合に、エラーを表示し、その場でIDを入力し直せるようにする。整数を読み取れたら検索を実行し、結果を表示してメニューに戻る。

## 残タスク

### 1. レビュー指摘の反映状況を確認する

- [ ] `Main.java` に `import java.util.InputMismatchException;` があることを確認する。
- [ ] `case 3` で、IDの入力案内と `scanner.nextInt()` が再入力ループ内にあることを確認する。
- [ ] `catch (InputMismatchException e)` でエラーを表示し、`scanner.next()` で不正な入力を1つ読み捨てる。続けて同じ場所でID入力を促す。
- [ ] IDを読み取れたらループを抜け、既存の検索処理を1回呼ぶ。
- [ ] `NullPointerException` の `catch` を削除し、未登録IDの案内は既存の検索処理に任せる。

### 2. ビルドして起動する

- [ ] 変更を保存し、`EmployeeManagement` フォルダーの PowerShell でコンパイルする。
- [ ] `$LASTEXITCODE` が `0` であることを確認し、作り直したクラスでアプリを起動する。

~~~powershell
& "$env:JAVA_HOME/bin/javac.exe" -encoding UTF-8 -d out (Get-ChildItem -Path src -Filter '*.java' -File).FullName
$LASTEXITCODE
~~~

~~~powershell
chcp 65001
& "$env:JAVA_HOME/bin/java.exe" '-Dfile.encoding=UTF-8' -cp out java_practice.EmployeeManagement.Main
~~~

### 3. テストして結果を記録する

- [ ] `04_test_specification.md` の①と③で、登録済みIDを `101` から `1` にそろえる。④の実施日・実行結果欄を追加する。
- [ ] 新規起動後、メニュー `2` で社員を1人登録する。各ケースはメニュー `3` から始める。

| ケース | 入力 | 期待結果 |
|---|---|---|
| ① 登録済み | `1` | 該当社員の情報を表示し、メニューに戻る |
| ② 未登録 | `999` | 未登録の案内を表示し、メニューに戻る |
| ③ 誤入力からの復帰 | `abc` → `1` | エラーを1回表示し、その場で再入力できる。`1` で社員情報を表示し、メニューに戻る |
| ④ 連続誤入力・範囲外 | `abc` → `2147483648` → `1` | 最初の2入力でそれぞれエラーを1回表示し、その場で再入力できる。`1` で社員情報を表示し、メニューに戻る |

- [ ] 各ケースの実施日・実際の表示・合否を `04_test_specification.md` に記録する。

## 完了条件

ビルドが成功し、4ケースがすべて通る。③と④では、入力エラーの直後にメニューへ戻らず、メニュー `3` を選び直さずに検索まで進めることを確認する。