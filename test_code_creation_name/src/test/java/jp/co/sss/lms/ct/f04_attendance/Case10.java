package jp.co.sss.lms.ct.f04_attendance;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
 * 結合テスト 勤怠管理機能
 * ケース10
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース10 受講生 勤怠登録 正常系")
public class Case10 {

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
	@DisplayName("テスト03 上部メニューの「勤怠」リンクから勤怠管理画面に遷移")
	void test03() {
		//勤怠リンクをクリック
		WebElement attendanceElement = webDriver.findElement(By.linkText("勤怠"));
		attendanceElement.click();
		//アラートのOKをクリック
		WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		
		//タイトルの確認
		assertEquals("勤怠情報変更｜LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「出勤」ボタンを押下し出勤時間を登録")
	void test04() {
		//出勤ボタンをクリック
		WebElement punchInElement = webDriver.findElement(By.name("punchIn"));
		punchInElement.click();
		
		//クリックした時間を取得
		LocalDateTime nowDate = LocalDateTime.now();
		// 表示形式を指定
		DateTimeFormatter time = DateTimeFormatter.ofPattern("HH:mm");
		String formatNowDate = time.format(nowDate);
		
		//確認ダイアログのOKをクリック
		WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		
		//出勤時間の確認
		List<WebElement> tables = webDriver.findElements(By.cssSelector("tbody tr"));
		WebElement table = tables.get(1);
		List<WebElement> cells = table.findElements(By.tagName("td"));
		WebElement cell = cells.get(2);
		assertEquals(formatNowDate,cell.getText());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(5)
	@DisplayName("テスト05 「退勤」ボタンを押下し退勤時間を登録")
	void test05() {
		//退勤ボタンをクリック
		WebElement punchOutElement = webDriver.findElement(By.name("punchOut"));
		punchOutElement.click();
		
		//クリックした時間を取得
		LocalDateTime nowDate = LocalDateTime.now();
		//表示形式を指定
		DateTimeFormatter time = DateTimeFormatter.ofPattern("HH:mm");
		String formatNowDate = time.format(nowDate);
		
		//確認ダイアログのOKをクリック
		WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		
		//退勤時間の確認
		List<WebElement> tables = webDriver.findElements(By.cssSelector("tbody tr"));
		WebElement table = tables.get(1);
		List<WebElement> cells = table.findElements(By.tagName("td"));
		WebElement cell = cells.get(3);
		assertEquals(formatNowDate,cell.getText());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

}
