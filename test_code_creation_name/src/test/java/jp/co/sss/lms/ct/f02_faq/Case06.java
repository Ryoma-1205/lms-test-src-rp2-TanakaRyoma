package jp.co.sss.lms.ct.f02_faq;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * 結合テスト よくある質問機能
 * ケース06
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース06 カテゴリ検索 正常系")
public class Case06 {

	/** 前処理 */
	@BeforeAll
	static void before() {
		createDriver();
		goTo("http://localhost:8080/lms");
	}

	/** 後処理 */
	@AfterAll
	static void after() {
		closeDriver();
	}

	@Test
	@Order(1)
	@DisplayName("テスト01 トップページURLでアクセス")
	void test01() {
		//ログインボタンの確認
		WebElement loginElement = webDriver.findElement(By.cssSelector("input[class='btn btn-primary']"));
		assertEquals("ログイン",loginElement.getAttribute("value"));
		//タイトルの確認
		assertEquals("ログイン | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(2)
	@DisplayName("テスト02 初回ログイン済みの受講生ユーザーでログイン")
	void test02() {
		//IDの入力
		WebElement idElement = webDriver.findElement(By.id("loginId"));
		idElement.clear(); // 初期値をクリア
		idElement.sendKeys("StudentAA01");
		//PWの入力
		WebElement passElement = webDriver.findElement(By.id("password"));
		passElement.clear();
		passElement.sendKeys("PassAA01Test");
		//ログインボタンをクリック
		WebElement loginElement = webDriver.findElement(By.cssSelector("input[class='btn btn-primary']"));
		loginElement.click();
		//タイトルの確認
		assertEquals("コース詳細 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(3)
	@DisplayName("テスト03 上部メニューの「ヘルプ」リンクからヘルプ画面に遷移")
	void test03() {
		//機能のドロップダウンクリック
		WebElement functionElement = webDriver.findElement(By.linkText("機能"));
		functionElement.click();
		//ヘルプリンクをクリック
		WebElement helpElement = webDriver.findElement(By.linkText("ヘルプ"));
		helpElement.click();
		//タイトルの確認
		assertEquals("ヘルプ | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「よくある質問」リンクからよくある質問画面を別タブに開く")
	void test04() {
		//よくある質問リンクをクリック
		WebElement questionElement = webDriver.findElement(By.linkText("よくある質問"));
		questionElement.click();
		//タブ切り替え
		Object[] windowHandles=webDriver.getWindowHandles().toArray();
		webDriver.switchTo().window((String) windowHandles[1]);
		//タイトルの確認
		assertEquals("よくある質問 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(5)
	@DisplayName("テスト05 カテゴリ検索で該当カテゴリの検索結果だけ表示")
	void test05() {
		//【研修関係】リンクをクリック
		WebElement trainingElement = webDriver.findElement(By.linkText("【研修関係】"));
		trainingElement.click();
		//検索結果が見えるようにスクロール
		WebElement root = webDriver.findElement(By.tagName("body"));
		scrollTo(String.valueOf(root.getSize().getHeight()));
		//エビデンス撮影
		getEvidence(new Object(){});
		
		List<WebElement> questions = webDriver.findElements(By.tagName("dt"));
		List<String> categories = List.of("Q.キャンセル料・途中退校について","Q.研修の申し込みはどのようにすれば良いですか？");
		
		//カテゴリ検索の結果が正しいか確認
		for (int i = 0; i < questions.size(); i++) {
		    String question = questions.get(i).getText();
		    String category = categories.get(i);
		    
		    assertEquals(question,category);
		}
		
	}

	@Test
	@Order(6)
	@DisplayName("テスト06 検索結果の質問をクリックしその回答を表示")
	void test06() {
		//質問をクリック
		WebElement qandaElement = webDriver.findElement(By.cssSelector("dt[class='mb10']"));
		qandaElement.click();
		//回答が表示されているか確認
		WebElement ansElement = webDriver.findElement(By.cssSelector("span[class='text-warning mr10']"));
		assertEquals("A.",ansElement.getText());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

}
