# Лаб 15 — Git workflow, PR review, CI

**Оюутан:** Д.Нурсолтан

**Код:** В232270039

## Орчны хувилбар (`results/versions.txt`)

```text
openjdk version "21.0.13.1" 2026-11-17
Apache Maven 3.9.9
Java version: 21.0.13.1, vendor: Debian
OS name: linux
```

## Хэсэг 1 — хамгаалагдсан `main`

`main` салбарт дараах хамгаалалтын тохиргоог хэрэглэв:

- Target branch: `main`; ruleset enforcement: Active.
- Өөрчлөлтийг зөвхөн Pull Request-аар оруулах.
- Required approvals: 0 (ганцаарчилсан ажил).
- Merge хийхийн өмнө `build` status check амжилттай байх, салбар шинэчлэгдсэн байх.
- Force push-ийг хориглох; bypass list хоосон.

Шууд push хийхэд GitHub `GH013: Repository rule violations found` гэж татгалзсан. Хариунд `Changes must be made through a pull request` болон `Required status check "build" is expected` гэж гарсан; бүтэн гаралт [results/direct-push-rejected.txt](results/direct-push-rejected.txt)-д бий.

## Хэсэг 2–3 — PR #1 ба review

[PR #1 — multiply, divide](https://github.com/Nursultan0511/lab15-sqat_a/pull/1) нь `Calculator`-т үржүүлэх, хуваах үйлдэл болон тестүүд нэмсэн. Review-ийн саналуудыг merge-ийн дараах өөрчлөлтүүдтэй нь доор нэгтгэв.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| Хоёр сөрөг тоог үржүүлэх тест байгаагүй. | Тест, BVA | **Зассан:** `multiplyTwoNegativeNumbers` тест нэмсэн. |
| Бүхэл хуваалтын тэг рүү таслах зан төлөв Javadoc-д тодорхойгүй байв. | Зөв байдал, уншигдах байдал | **Зассан:** Javadoc-ийг тодруулж, үлдэгдэлтэй сөрөг хуваалтын тестээр баталсан. |
| Том `int` утгын үржвэр overflow болж болно. | Зөв байдал, дизайн | **Няцаасан:** даалгавар overflow-ийн бодлого заагаагүй; `add`/`subtract` мөн Java-ийн энгийн `int` арифметик ашигладаг. |
| `Integer.MIN_VALUE / -1` хязгаарын тест дутуу. | Тест, BVA | **Няцаасан:** энэ тохиолдлын overflow-ийн бодлого шаардлагад байхгүй тул Java-ийн `int` зан төлөвийг хэвээр үлдээсэн. |

PR #1 merge хийгдсэний дараа review хийх боломж гарсан тул эдгээрийг тухайн PR дээр inline байдлаар нийтлээгүй; шийдвэрүүдийг энэ тайланд баримтжуулав.

## Хэсэг 4 — PR #2 ба CI хаалгууд

[PR #2 — percent тооцоолол](https://github.com/Nursultan0511/lab15-sqat_a/pull/2) гурван commit-оор нээгдэж, review-ийн дараа merge хийгдсэн. Доорх Checkstyle болон JaCoCo-ийн улаан үр дүнг локал `mvn -B verify`-ээр гаргаж логт хадгалсан; гурван commit-ийг GitHub руу нэг push-ээр явуулсан тул GitHub Actions дээр завсрын хоёр улаан run гараагүй. PR-ийн эцсийн `build` шалгалт ногоон болсон.

**1-р commit — Checkstyle унасан:** [results/pr2-1-checkstyle.txt](results/pr2-1-checkstyle.txt)-д нэршил, хаалт, операторын зайтай холбоотой зургаан зөрчил байна.

```text
[ERROR] ... MethodName: Name 'Percent_Of' must match pattern ...
[ERROR] ... NeedBraces: 'if' construct must use '{}'s.
[ERROR] ... WhitespaceAround: '*' ...
[ERROR] ... WhitespaceAround: '/' ...
[ERROR] ... You have 6 Checkstyle violations.
```

**2-р commit — JaCoCo хамралт унасан:** хэв маягийг зассаны дараа Checkstyle тэнцсэн ч тестгүй гурван мөр хамрагдаагүй тул [results/pr2-2-coverage.txt](results/pr2-2-coverage.txt)-д дараах үр дүн гарсан.

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[ERROR] ... Coverage checks have not been met.
```

**3-р commit — засварын дараах амжилт:** тэг хуваарь, эерэг болон сөрөг хувийн тооцооны тестүүд нэмсний дараа [results/pr2-3-green.txt](results/pr2-3-green.txt)-д 10 тест амжилттай, JaCoCo босго хангасан, `BUILD SUCCESS` гэж гарсан.

Эхний логт JaCoCo гараагүй нь Maven-ийн lifecycle-ийн дарааллаас болсон: Checkstyle-ийн `check` goal `validate` шатанд ажиллаж, зөрчил илэрвэл build-ийг зогсооно. `verify` шатанд холбогдсон JaCoCo-ийн report болон coverage check-д Maven хүрэхгүй учраас эхний логт JaCoCo мөр байхгүй.

## Дүгнэлт

Review нь сөрөг × сөрөг үржүүлэх тест дутуу, мөн бүхэл хуваалтын тэг рүү таслах зан төлөвийг тайлбарлах шаардлагатайг олж харсан. CI эдгээр утгын шаардлагыг өөрөө таамаглаж илрүүлж чадахгүй, харин тест болон тайлбар нэмэгдсэний дараа үр дүнг автоматаар шалгасан. Харин Checkstyle-ийн зургаан хэв маягийн зөрчлийг CI шууд илрүүлсэн. Зөвхөн хэв маягийг зассаны дараа JaCoCo-ийн 0.70 хамралт ил гарч, шалгалтууд шат дарааллаар ажилладгийг харуулсан. Энэ туршлага жижиг өөрчлөлт бүрийг хурдан шалгах нь улаан шалтгааныг ялгахад тусалдгийг харууллаа. Лекц 15-ын жижиг PR, түргэн эргэлтийн зарчим миний хувьд үр дүнтэй байв. Би энэ branch → PR → review → CI → merge урсгалыг курсын төслүүддээ ашиглана.

## CI-ийн хаалгууд

`mvn -B verify` дараах гурван хаалгыг ажиллуулна:

1. **Checkstyle** — `checkstyle.xml`-ийн хэв маягийн дүрэм.
2. **Surefire** — нэгжийн тестүүд.
3. **JaCoCo** — шугамын хамралт 80%-иас доошгүй байх.

```bash
mvn -B verify
```
