package jp.co.sss.lms.ct.f03_report;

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
 * 結合テスト レポート機能
 * ケース08
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース08 受講生 レポート修正(週報) 正常系")
public class Case08 {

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
	@DisplayName("テスト03 提出済の研修日の「詳細」ボタンを押下しセクション詳細画面に遷移")
	void test03() {
		List<WebElement> tables = webDriver.findElements(By.tagName("tr"));
		//二行目指定
		WebElement table = tables.get(1);
		//下部にスクロール(上部のバーにかぶらないように100p引く)
		int navi = 100;
		scrollTo(String.valueOf(table.getLocation().getY()-navi));
		//詳細ボタンをクリック
		WebElement detailElement = table.findElement(By.cssSelector("input[value='詳細']"));
		detailElement.click();
		
		pageLoadTimeout(10);
		//タイトルの確認
		assertEquals("セクション詳細 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「確認する」ボタンを押下しレポート登録画面に遷移")
	void test04() {
		//下部にスクロール
		WebElement root = webDriver.findElement(By.tagName("body"));
		scrollTo(String.valueOf(root.getSize().getHeight()));
		//提出するボタンをクリック
		WebElement submitElement = webDriver.findElement(By.cssSelector("input[value*='週報']"));
		submitElement.click();
		pageLoadTimeout(10);
		//タイトルの確認
		assertEquals("レポート登録 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(5)
	@DisplayName("テスト05 報告内容を修正して「提出する」ボタンを押下しセクション詳細画面に遷移")
	void test05() {
		//入力個所を指定
		List<WebElement> texts = webDriver.findElements(By.tagName("textarea"));
		WebElement text = texts.get(1);
		//入力個所にスクロール(上部のバーにかぶらないように100p引く)
		int navi = 100;
		scrollTo(String.valueOf(text.getLocation().getY()-navi));
		//エビデンス撮影(修正前エビデンス)
		getEvidence(new Object(){},"1");
		//報告内容の修正入力
		text.clear(); // 初期値をクリア
		text.sendKeys("頑張りました。");
		//提出するボタンをクリック
		WebElement submitElement = webDriver.findElement(By.cssSelector("button[class='btn btn-primary']"));
		submitElement.click();
		pageLoadTimeout(10);
		//タイトルの確認
		assertEquals("セクション詳細 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){},"2");
	}

	@Test
	@Order(6)
	@DisplayName("テスト06 上部メニューの「ようこそ○○さん」リンクからユーザー詳細画面に遷移")
	void test06() {
		//ようこそ○○さんリンクをクリック
		WebElement userElement = webDriver.findElement(By.partialLinkText("ようこそ"));
		userElement.click();
		//タイトルの確認
		assertEquals("ユーザー詳細",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
		
	}

	@Test
	@Order(7)
	@DisplayName("テスト07 該当レポートの「詳細」ボタンを押下しレポート詳細画面で修正内容が反映される")
	void test07() {
		//該当のボタンを指定
		List<WebElement> buttons = webDriver.findElements(By.cssSelector("input[value='詳細']"));
		WebElement main = buttons.get(1);
		//下部にスクロール(上部のバーにかぶらないように100p引く)
		int navi = 100;
		scrollTo(String.valueOf(main.getLocation().getY()-navi));
		main.click();
		//タイトルの確認
		assertEquals("レポート詳細 | LMS",webDriver.getTitle());
		//該当のテキストを指定
		List<WebElement> tds = webDriver.findElements(By.tagName("td"));
		WebElement td = tds.get(4);
		//報告レポートが修正した内容になっているか確認
		assertEquals("頑張りました。",td.getText());
		//エビデンス撮影
		getEvidence(new Object(){});
	
	}

}
