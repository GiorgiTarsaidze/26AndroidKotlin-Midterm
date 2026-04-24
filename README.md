# Advanced Wealth Tracker

**Student:** Giorgi Tarsaidze  
**Package:** `com.example.shualeduri`

## Architecture

Single Activity (`MainActivity`) with 3 Fragments inside a **vertical** `ViewPager2` (surname *Tarsaidze* starts with consonant **T**) connected to a top `TabLayout`.

| Tab | Fragment | Purpose |
|-----|----------|---------|
| Input | `InputFragment` | Enter monthly income & expenses |
| Analytics | `AnalyticsFragment` | View calculated results |
| Profile | `ProfileFragment` | Student info & formula reference |

## K Coefficient Formula

```
K = 15 / 28 ≈ 0.5357
```

The K coefficient is the student's personal savings multiplier defined as `15.0 / 28.0`.

### Final Savings Calculation

```
Net Balance   = Income − Expenses
Final Savings = (Income − Expenses) × K
            = Net Balance × 0.5357
```

**Example:** Income = ₾3,840, Expenses = ₾1,340

```
Net Balance   = 3840 − 1340 = ₾2,500.00
Final Savings = 2500 × (15/28) = ₾1,339.29
```

## Resource ID Prefix

All View IDs use the prefix `gt_ze_`:

| ID | View |
|----|------|
| `gt_ze_et_income` | Income `EditText` |
| `gt_ze_et_expenses` | Expenses `EditText` |
| `gt_ze_btn_save` | Calculate & Save `Button` |
| `gt_ze_tv_net_balance` | Net Balance `TextView` |
| `gt_ze_tv_final_savings` | Final Savings `TextView` |
| `gt_ze_tv_income_display` | Income display `TextView` |
| `gt_ze_tv_expenses_display` | Expenses display `TextView` |
| `gt_ze_empty_state` | Empty state `View` |
| `gt_ze_data_container` | Data container `ScrollView` |
| `gt_ze_view_pager` | `ViewPager2` |
| `gt_ze_tab_layout` | `TabLayout` |

## Color Palette (from design)

| Token | Hex | Usage |
|-------|-----|-------|
| `gt_ze_bg` | `#0F1520` | App background |
| `gt_ze_bg_card` | `#192135` | Card background |
| `gt_ze_gold` | `#D4A843` | Primary accent |
| `gt_ze_green` | `#3DD68C` | Income / positive |
| `gt_ze_red` | `#F06565` | Expenses / negative |
| `gt_ze_white` | `#EEF2FA` | Primary text |

## Key Files

```
app/src/main/java/com/example/shualeduri/
├── WealthManager.kt         — Pure Kotlin: calculateNetBalance, calculateFinalSavings, K constant
├── InputFragment.kt         — EditText validation, setFragmentResult("wealth_data")
├── AnalyticsFragment.kt     — setFragmentResultListener, displays computed results
├── ProfileFragment.kt       — Static student info screen
├── WealthPagerAdapter.kt    — FragmentStateAdapter for ViewPager2
└── MainActivity.kt          — ViewPager2 (VERTICAL) + TabLayout + TabLayoutMediator
```

## Data Flow

```
InputFragment
  ├─ Validate income & expenses (setError on EditText)
  └─ setFragmentResult("wealth_data", bundle)
         ↓
AnalyticsFragment
  ├─ setFragmentResultListener("wealth_data")
  ├─ WealthManager.calculateNetBalance(income, expenses)
  ├─ WealthManager.calculateFinalSavings(income, expenses, K)
  └─ Update TextViews + ProgressBars
```

## ViewPager2 Orientation

`ORIENTATION_VERTICAL` — swipe **up/down** to switch tabs.  
Rule: vertical when student surname starts with a consonant (**T**arsaidze → consonant).
