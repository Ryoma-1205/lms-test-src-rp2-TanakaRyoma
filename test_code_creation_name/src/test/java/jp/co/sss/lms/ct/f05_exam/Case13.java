package jp.co.sss.lms.ct.f05_exam;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * 結合テスト 試験実施機能
 * ケース13
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース13 受講生 試験の実施 結果0点")
public class Case13 {

	/** テスト07およびテスト08 試験実施日時 */
	static Date date;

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
	@DisplayName("テスト03 「試験有」の研修日の「詳細」ボタンを押下しセクション詳細画面に遷移")
	void test03() {
		List<WebElement> tables = webDriver.findElements(By.tagName("tr"));
		// 試験有の研修行を探して詳細ボタンをクリック
		for (WebElement table : tables) {
			//下部にスクロール
			//上部のバーにかぶらないように100p引く
			int navi = 100;
			scrollTo(String.valueOf(table.getLocation().getY()-navi));
		    List<WebElement> cells = table.findElements(By.cssSelector("td[class='w10per']"));
		    //試験有の研修日の詳細ボタンをクリック
		    if (!cells.isEmpty() && cells.get(1).getText().contains("試験有")) {
		        WebElement detailElement = table.findElement(By.cssSelector("input[value='詳細']"));
		        detailElement.click();
		        break;
		    }
		}
		
		pageLoadTimeout(10);
		//タイトルの確認
		assertEquals("セクション詳細 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「本日の試験」エリアの「詳細」ボタンを押下し試験開始画面に遷移")
	void test04() {
		//詳細ボタンをクリック
		WebElement detailElement = webDriver.findElement(By.cssSelector("input[value='詳細']"));
		detailElement.click();
		
		pageLoadTimeout(10);
		//タイトルの確認
		assertEquals("試験【ITリテラシー①】 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(5)
	@DisplayName("テスト05 「試験を開始する」ボタンを押下し試験問題画面に遷移")
	void test05() {
		//試験を開始するボタンをクリック
		WebElement startElement = webDriver.findElement(By.cssSelector("input[value='試験を開始する']"));
		startElement.click();
		
		pageLoadTimeout(10);
		//タイトルの確認
		assertEquals("ITリテラシー① | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(6)
	@DisplayName("テスト06 未回答の状態で「確認画面へ進む」ボタンを押下し試験回答確認画面に遷移")
	void test06() {
		//確認画面へ進むボタンをクリック
		WebElement checkElement = webDriver.findElement(By.cssSelector("input[value='確認画面へ進む']"));
		//確認画面へ進むボタンまでスクロール(上部のバーにかぶらないように100p引く)
		int navi = 100;
		scrollTo(String.valueOf(checkElement.getLocation().getY()-navi));
		checkElement.click();
		
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(7)
	@DisplayName("テスト07 「回答を送信する」ボタンを押下し試験結果画面に遷移")
	void test07() throws InterruptedException {
		//回答を送信するボタンをクリック
		WebElement sendElement = webDriver.findElement(By.id("sendButton"));
		//回答を送信するボタンまでスクロール(上部のバーにかぶらないように100p引く)
		int navi = 100;
		scrollTo(String.valueOf(sendElement.getLocation().getY()-navi));
		sendElement.click();
		//アラートのOKをクリック
		WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(8)
	@DisplayName("テスト08 「戻る」ボタンを押下し試験開始画面に遷移後当該試験の結果が反映される")
	void test08() {
		//戻るボタンをクリック
		WebElement returnElement = webDriver.findElement(By.cssSelector("input[value='戻る']"));
		//戻るボタンまでスクロール(上部のバーにかぶらないように100p引く)
		int navi = 100;
		scrollTo(String.valueOf(returnElement.getLocation().getY()-navi));
		returnElement.click();
		
		//エビデンス撮影
		getEvidence(new Object(){});
	}

}
