package jp.co.sss.lms.ct.f02_faq;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.*;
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
 * ケース05
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース05 キーワード検索 正常系")
public class Case05 {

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
	@DisplayName("テスト05 キーワード検索で該当キーワードを含む検索結果だけ表示")
	void test05() {
		//キーワードの入力
		WebElement keywordElement = webDriver.findElement(By.id("form"));
		keywordElement.clear(); // 初期値をクリア
		keywordElement.sendKeys("研修");
		//検索ボタンをクリック
		WebElement searchElement = webDriver.findElement(By.cssSelector("input[value='検索']"));
		searchElement.click();
		//エビデンス撮影(キーワード入力)
		getEvidence(new Object(){},"1");
		//検索結果が見えるようにスクロール
		WebElement root = webDriver.findElement(By.tagName("body"));
		scrollTo(String.valueOf(root.getSize().getHeight()));
		//エビデンス撮影(検索結果)
		getEvidence(new Object(){},"2");
		
		List<WebElement> questions = webDriver.findElements(By.tagName("dt"));
		List<WebElement> answers = webDriver.findElements(By.tagName("dd"));
		//回答を全部開く
		for (WebElement question : questions) {
		    question.click();
		    scrollTo(String.valueOf(root.getSize().getHeight()));
		}
		// 質問と答えのどちらかに検索キーワードが含まれていることを確認
		for (int i = 0; i < questions.size(); i++) {
		    String qAndA = questions.get(i).getText() + answers.get(i).getText();
		    assertThat(qAndA, containsString("研修"));
		}
		
		//画面スクロールを最上部に戻す
		scrollTo("0");
	}
	
	@Test
	@Order(6)
	@DisplayName("テスト06 「クリア」ボタン押下で入力したキーワードを消去")
	void test06() {
		//クリアボタンをクリック
		WebElement clearElement = webDriver.findElement(By.cssSelector("input[value='クリア']"));
		clearElement.click();
		//キーワードがクリアされているか確認
		WebElement keywordElement = webDriver.findElement(By.id("form"));
		assertEquals("",keywordElement.getText());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

}
