# 次週（12/7〜12/11）に持ち越す作業

## 社員管理のID検索例外の残り（Q15）

現状は、try-catch で例外を捕捉した後、ID入力に戻らず検索処理が終わってしまう。

- [ ] src/Main.java に import java.util.InputMismatchException; があるか確認する。
- [ ] case 3 のID入力案内と scanner.nextInt() を再入力ループに入れる。
- [ ] InputMismatchException を捕捉したらエラーを表示し、scanner.next() で不正な入力を1つ消費してIDを聞き直す。
- [ ] int を読み取れたらループを抜け、既存の検索処理を1回呼ぶ。
- [ ] NullPointerException の catch が残っていれば削除し、未登録IDの案内は既存の検索処理に任せる。

## ビルドと起動

EmployeeManagement フォルダーの PowerShell でコンパイルする。

~~~powershell
& "$env:JAVA_HOME/bin/javac.exe" -encoding UTF-8 -d out (Get-ChildItem -Path src -Filter '*.java' -File).FullName
$LASTEXITCODE
~~~

終了コードが 0 なら起動する。

~~~powershell
chcp 65001
& "$env:JAVA_HOME/bin/java.exe" '-Dfile.encoding=UTF-8' -cp out java_practice.EmployeeManagement.Main
~~~

## テストを最後まで通す

新規起動後、メニュー 2 で社員を1人登録する。以下は割り当てられたIDが 1 の場合。各ケースはメニュー 3 から始める。

| ケース | 入力 | 期待結果 |
|---|---|---|
| ① 登録済み | 1 | 該当社員の情報を表示してメニューに戻る |
| ② 未登録 | 999 | 未登録の案内を表示してメニューに戻る |
| ③ 誤入力からの復帰 | abc → 1 | エラーを1回表示してIDを聞き直す。1 で社員情報を表示してメニューに戻る |
| ④ 連続誤入力と範囲外 | abc → 2147483648 → 1 | 最初の2入力でエラーを各1回表示してIDを聞き直す。1 で社員情報を表示してメニューに戻る |

- [ ] 04_test_specification.md の①と③に 101 が残っていれば、登録済みIDに合わせる。④の実施日・実行結果欄を追加する。
- [ ] 全4件を実行し、③と④はメニュー 3 を選び直さずに検索できることを確認する。
- [ ] ケース仕様書に実施日・実際の表示・合否を反映し、コードと文書をコミットする。

## 完了条件

ビルド成功、4件すべて合格、ケース仕様書への結果反映、コミットまで完了している。
