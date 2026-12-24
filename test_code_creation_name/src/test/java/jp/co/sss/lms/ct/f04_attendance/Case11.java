package jp.co.sss.lms.ct.f04_attendance;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * 結合テスト 勤怠管理機能
 * ケース11
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース11 受講生 勤怠直接編集 正常系")
public class Case11 {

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
	@DisplayName("テスト04 「勤怠情報を直接編集する」リンクから勤怠情報直接変更画面に遷移")
	void test04() {
		//勤怠情報を直接編集するリンクをクリック
		WebElement updateElement = webDriver.findElement(By.linkText("勤怠情報を直接編集する"));
		updateElement.click();
		
		//タイトルの確認
		assertEquals("勤怠情報変更｜LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(5)
	@DisplayName("テスト05 すべての研修日程の勤怠情報を正しく更新し勤怠管理画面に遷移")
	void test05() {
		List<WebElement> tables = webDriver.findElements(By.cssSelector("tbody tr"));
		//全ての時間を選択
		for(int i = 0; i < tables.size(); i++) {
			//出勤(時間)の選択
			Select startHour = new Select(webDriver.findElement(By.id("startHour"+i)));
			startHour.selectByIndex(10);//09
			//出勤(分)の選択
			Select startMinute = new Select(webDriver.findElement(By.id("startMinute"+i)));
			startMinute.selectByIndex(1);//00
			//退勤(時間)の選択
			Select endHour = new Select(webDriver.findElement(By.id("endHour"+i)));
			endHour.selectByIndex(19);//18
			//退勤(分)の選択
			Select endMinute = new Select(webDriver.findElement(By.id("endMinute"+i)));
			endMinute.selectByIndex(1);//00
		}
		
		WebElement updateElement = webDriver.findElement(By.name("complete"));
		//更新ボタンまでスクロール(上部のバーにかぶらないように100p引く)
		int navi = 100;
		scrollTo(String.valueOf(updateElement.getLocation().getY()-navi));
		//更新ボタンをクリック
		updateElement.click();
		//確認ダイアログのOKをクリック
		WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		
		List<WebElement> afterTables = webDriver.findElements(By.cssSelector("tbody tr"));
		for(WebElement afterTable : afterTables) {
			List<WebElement> cells = afterTable.findElements(By.tagName("td"));
			//出勤時間の確認
			WebElement start = cells.get(2);
			assertEquals("09:00",start.getText());
			//退勤時間の確認
			WebElement end = cells.get(3);
			assertEquals("18:00",end.getText());
		}
		
		//エビデンス撮影
		getEvidence(new Object(){});
		
	}

}
