# 「機能3: 社員ID検索について」

- ./src/Main.javaにて呼び出されているexploreEmployeeByIdメソッド（社員ID検索機能）の詳細について記載。

## 入力

- Scannerで受け取った社員ID（int型）についてデータを受け取る。

## 処理

- 同フォルダ配下(srcフォルダ内)のEmployeeService.javaで実装されているexploreEmployeeByIdメソッドでは、int型のemployeeId変数を引数に、for分で一致するidの登録情報(名前、年齢、収入)について参照し、出力表示する。

### 例外処理

- データ受け取り時に、IDとして未登録の数値や数値以外の入力値を受け取った場合、例外処理を実施する。

## 表示

- 当該メソッド(exploreEmployeeByID)では、中のif文(条件分岐)で、どうjavaファイルに定義されたdisplayEmployeeDetailsメソッドを呼び出し、System.out.printlnですべての登録情報（社員ID,名前,月給,年収）について出力して表示する。

