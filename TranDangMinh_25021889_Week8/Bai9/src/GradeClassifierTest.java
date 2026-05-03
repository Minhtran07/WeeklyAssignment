// ============================================================
// BÀI 9: THE BUGGY TRAP – GradeClassifierTest
// ============================================================
//
// Thiết kế EP (dựa theo JavaDoc):
//   EC1: gpa < 0.0           → IllegalArgumentException
//   EC2: 0.0 <= gpa < 5.0    → "Yếu"
//   EC3: 5.0 <= gpa < 6.5    → "Trung bình"
//   EC4: 6.5 <= gpa < 8.0    → "Khá"
//   EC5: 8.0 <= gpa <= 10.0  → "Giỏi"
//   EC6: gpa > 10.0           → IllegalArgumentException
//
// Thiết kế BVA tại các ranh giới 0.0, 5.0, 6.5, 8.0, 10.0:
//   0.0:  -0.1 (exception), 0.0 (Yếu), 0.1 (Yếu)
//   5.0:  4.9 (Yếu), 5.0 (Trung bình), 5.1 (Trung bình)
//   6.5:  6.4 (Trung bình), 6.5 (Khá), 6.6 (Khá)
//   8.0:  7.9 (Khá), 8.0 (Giỏi), 8.1 (Giỏi)
//   10.0: 9.9 (Giỏi), 10.0 (Giỏi), 10.1 (exception)
//
// Bug phát hiện: code gốc dùng "gpa <= 5.0" → gpa=5.0 trả "Yếu" thay vì "Trung bình"
//   Test FAIL: tc_bva_exactly5_0 (expected "Trung bình", actual "Yếu")
// Sau khi sửa thành "gpa < 5.0" → tất cả test PASS.
// ============================================================

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class GradeClassifierTest {

    // ===== EP =====
    @Test
    void ep_negativeGpa_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.classifyGrade(-1.0));
    }

    @Test
    void ep_midYeu_returnsYeu() {
        assertEquals("Yếu", GradeClassifier.classifyGrade(2.5));
    }

    @Test
    void ep_midTrungBinh_returnsTrungBinh() {
        assertEquals("Trung bình", GradeClassifier.classifyGrade(5.8));
    }

    @Test
    void ep_midKha_returnsKha() {
        assertEquals("Khá", GradeClassifier.classifyGrade(7.2));
    }

    @Test
    void ep_midGioi_returnsGioi() {
        assertEquals("Giỏi", GradeClassifier.classifyGrade(9.0));
    }

    @Test
    void ep_above10_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.classifyGrade(11.0));
    }

    // ===== BVA tại 0.0 =====
    @Test
    void bva_exactly0_0_returnsYeu() {
        assertEquals("Yếu", GradeClassifier.classifyGrade(0.0));
    }

    @Test
    void bva_justAbove0_returnsYeu() {
        assertEquals("Yếu", GradeClassifier.classifyGrade(0.1));
    }

    // ===== BVA tại 5.0 (ranh giới bug) =====
    @Test
    void bva_justBelow5_returnsYeu() {
        assertEquals("Yếu", GradeClassifier.classifyGrade(4.9));
    }

    @Test
    void bva_exactly5_0_returnsTrungBinh() {
        // Bug gốc: code gốc sẽ FAIL ở đây (trả "Yếu" thay vì "Trung bình")
        assertEquals("Trung bình", GradeClassifier.classifyGrade(5.0));
    }

    @Test
    void bva_justAbove5_returnsTrungBinh() {
        assertEquals("Trung bình", GradeClassifier.classifyGrade(5.1));
    }

    // ===== BVA tại 6.5 =====
    @Test
    void bva_justBelow6_5_returnsTrungBinh() {
        assertEquals("Trung bình", GradeClassifier.classifyGrade(6.4));
    }

    @Test
    void bva_exactly6_5_returnsKha() {
        assertEquals("Khá", GradeClassifier.classifyGrade(6.5));
    }

    @Test
    void bva_justAbove6_5_returnsKha() {
        assertEquals("Khá", GradeClassifier.classifyGrade(6.6));
    }

    // ===== BVA tại 8.0 =====
    @Test
    void bva_justBelow8_returnsKha() {
        assertEquals("Khá", GradeClassifier.classifyGrade(7.9));
    }

    @Test
    void bva_exactly8_0_returnsGioi() {
        assertEquals("Giỏi", GradeClassifier.classifyGrade(8.0));
    }

    @Test
    void bva_justAbove8_returnsGioi() {
        assertEquals("Giỏi", GradeClassifier.classifyGrade(8.1));
    }

    // ===== BVA tại 10.0 =====
    @Test
    void bva_justBelow10_returnsGioi() {
        assertEquals("Giỏi", GradeClassifier.classifyGrade(9.9));
    }

    @Test
    void bva_exactly10_0_returnsGioi() {
        assertEquals("Giỏi", GradeClassifier.classifyGrade(10.0));
    }

    // ===== Exception với assertThrows + kiểm tra message =====
    @Test
    void bva_negativeMinus0_1_throwsWithMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> GradeClassifier.classifyGrade(-0.1));
        assertTrue(ex.getMessage().contains("-0.1"),
                "Message phải chứa giá trị GPA không hợp lệ: " + ex.getMessage());
    }

    @Test
    void bva_above10_1_throwsWithMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> GradeClassifier.classifyGrade(10.1));
        assertTrue(ex.getMessage().contains("10.1"),
                "Message phải chứa giá trị GPA không hợp lệ: " + ex.getMessage());
    }
}
