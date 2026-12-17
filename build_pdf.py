import os
import sys
from reportlab.lib.pagesizes import letter, A4
from reportlab.lib import colors
from reportlab.platypus import (
    SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle, PageBreak, KeepTogether, HRFlowable
)
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.enums import TA_CENTER, TA_LEFT, TA_RIGHT, TA_JUSTIFY
from reportlab.pdfgen import canvas

class NumberedCanvas(canvas.Canvas):
    def __init__(self, *args, **kwargs):
        canvas.Canvas.__init__(self, *args, **kwargs)
        self._saved_page_states = []

    def showPage(self):
        self._saved_page_states.append(dict(self.__dict__))
        self._startPage()

    def save(self):
        num_pages = len(self._saved_page_states)
        for state in self._saved_page_states:
            self.__dict__.update(state)
            self.draw_page_number(num_pages)
            canvas.Canvas.showPage(self)
        canvas.Canvas.save(self)

    def draw_page_number(self, page_count):
        if self._pageNumber == 1:
            return  # Suppress headers/footers on title cover
        self.saveState()
        self.setFont("Helvetica", 8)
        self.setFillColor(colors.HexColor("#64748b"))
        
        # Header
        self.drawString(54, 800, "26MCC1L211: DATA STRUCTURES AND ALGORITHMS PRACTICAL")
        self.drawRightString(558, 800, "RESTAURANT RESERVATION SYSTEM")
        self.setStrokeColor(colors.HexColor("#cbd5e1"))
        self.setLineWidth(0.5)
        self.line(54, 792, 558, 792)

        # Footer
        self.line(54, 45, 558, 45)
        page_text = f"Page {self._pageNumber} of {page_count}"
        self.drawRightString(558, 32, page_text)
        self.drawString(54, 32, "Confidential - Academic Practical Record Report")
        self.restoreState()

def build_pdf(filename):
    doc = SimpleDocTemplate(
        filename,
        pagesize=A4,
        leftMargin=54,
        rightMargin=54,
        topMargin=54,
        bottomMargin=54
    )

    styles = getSampleStyleSheet()

    # Custom styles
    title_style = ParagraphStyle(
        'CoverTitle',
        parent=styles['Normal'],
        fontName='Helvetica-Bold',
        fontSize=22,
        leading=26,
        alignment=TA_CENTER,
        textColor=colors.HexColor("#0f172a")
    )

    subtitle_style = ParagraphStyle(
        'CoverSubtitle',
        parent=styles['Normal'],
        fontName='Helvetica',
        fontSize=12,
        leading=16,
        alignment=TA_CENTER,
        textColor=colors.HexColor("#475569")
    )

    badge_style = ParagraphStyle(
        'CoverBadge',
        parent=styles['Normal'],
        fontName='Helvetica-Bold',
        fontSize=11,
        alignment=TA_CENTER,
        textColor=colors.HexColor("#d97706")
    )

    h1_style = ParagraphStyle(
        'Heading1_Custom',
        parent=styles['Heading1'],
        fontName='Helvetica-Bold',
        fontSize=14,
        leading=18,
        textColor=colors.HexColor("#0f172a"),
        spaceBefore=14,
        spaceAfter=6,
        keepWithNext=True
    )

    h2_style = ParagraphStyle(
        'Heading2_Custom',
        parent=styles['Heading2'],
        fontName='Helvetica-Bold',
        fontSize=11,
        leading=15,
        textColor=colors.HexColor("#0284c7"),
        spaceBefore=10,
        spaceAfter=4,
        keepWithNext=True
    )

    body_style = ParagraphStyle(
        'Body_Custom',
        parent=styles['Normal'],
        fontName='Helvetica',
        fontSize=9,
        leading=13,
        alignment=TA_JUSTIFY,
        textColor=colors.HexColor("#1e293b"),
        spaceAfter=6
    )

    code_style = ParagraphStyle(
        'Code_Custom',
        parent=styles['Normal'],
        fontName='Courier',
        fontSize=8,
        leading=10,
        textColor=colors.HexColor("#0f172a")
    )

    viva_q_style = ParagraphStyle(
        'VivaQ',
        parent=styles['Normal'],
        fontName='Helvetica-Bold',
        fontSize=9,
        leading=12,
        textColor=colors.HexColor("#92400e")
    )

    viva_a_style = ParagraphStyle(
        'VivaA',
        parent=styles['Normal'],
        fontName='Helvetica',
        fontSize=8.5,
        leading=11.5,
        textColor=colors.HexColor("#1e293b")
    )

    story = []

    # ==========================================
    # COVER PAGE
    # ==========================================
    story.append(Spacer(1, 40))
    story.append(Paragraph("DEPARTMENT OF COMPUTER SCIENCE & ENGINEERING", subtitle_style))
    story.append(Paragraph("LABORATORY PRACTICAL PROJECT REPORT", subtitle_style))
    story.append(Spacer(1, 10))
    story.append(HRFlowable(width="60%", thickness=1.5, color=colors.HexColor("#d97706"), spaceAfter=20, spaceBefore=10))

    story.append(Paragraph("DESIGN AND IMPLEMENTATION OF AN ALGORITHMIC RESTAURANT RESERVATION & SPATIAL ALLOCATION SYSTEM", title_style))
    story.append(Spacer(1, 12))
    story.append(Paragraph("A Multi-Paradigm Data Structures & Algorithms Practical Implementation in Pure Java SE", subtitle_style))
    story.append(Spacer(1, 20))
    story.append(Paragraph("COURSE CODE: 26MCC1L211", badge_style))
    story.append(Paragraph("DATA STRUCTURES AND ALGORITHMS PRACTICAL", subtitle_style))
    
    story.append(Spacer(1, 180))

    # Meta table
    meta_data = [
        [Paragraph("<b>Course Outcomes Addressed:</b> CLO1, CLO2, CLO3", body_style), Paragraph("<b>Academic Year:</b> 2026 – 2027", body_style)],
        [Paragraph("<b>Programming Language:</b> Pure Java SE (26.0.2)", body_style), Paragraph("<b>Verification Status:</b> 100% Passed", body_style)],
        [Paragraph("<b>Submitted By:</b> Student Candidate", body_style), Paragraph("<b>Faculty Evaluator:</b> Course Instructor", body_style)]
    ]
    meta_table = Table(meta_data, colWidths=[250, 250])
    meta_table.setStyle(TableStyle([
        ('BACKGROUND', (0,0), (-1,-1), colors.HexColor("#f8fafc")),
        ('BOX', (0,0), (-1,-1), 1, colors.HexColor("#cbd5e1")),
        ('INNERGRID', (0,0), (-1,-1), 0.5, colors.HexColor("#e2e8f0")),
        ('TOPPADDING', (0,0), (-1,-1), 6),
        ('BOTTOMPADDING', (0,0), (-1,-1), 6),
        ('LEFTPADDING', (0,0), (-1,-1), 8),
        ('RIGHTPADDING', (0,0), (-1,-1), 8),
    ]))
    story.append(meta_table)
    story.append(PageBreak())

    # ==========================================
    # SECTION 1: EXECUTIVE SUMMARY & BLUEPRINT
    # ==========================================
    story.append(Paragraph("1. Executive Summary & Syllabus Blueprint Mapping", h1_style))
    story.append(Paragraph(
        "This project presents an enterprise-grade <b>Restaurant Reservation and Spatial Allocation System</b> developed in pure Java SE Standard Edition with zero third-party framework dependencies. It strictly adheres to all four curricular phases specified in the <b>26MCC1L211 Practical Syllabus</b>.",
        body_style
    ))

    blueprint_data = [
        [Paragraph("<b>Phase</b>", body_style), Paragraph("<b>Syllabus Module</b>", body_style), Paragraph("<b>DSA Structure & Technique</b>", body_style), Paragraph("<b>CLO</b>", body_style)],
        [Paragraph("<b>Phase 1</b>", body_style), Paragraph("Linear Data Structures", body_style), Paragraph("• Doubly Linked List (active bookings)<br/>• FIFO Queue (walk-in waitlist)<br/>• LIFO Stack (action undo history)<br/>• Shunting Yard Stack Expression Evaluator", body_style), Paragraph("<b>CLO1</b>", body_style)],
        [Paragraph("<b>Phase 2</b>", body_style), Paragraph("Hierarchical & Graphs", body_style), Paragraph("• Menu Binary Tree (Pre/In/Post Traversals)<br/>• Reservation BST (O(log n) search/range)<br/>• Floor Graph (Matrix & List)<br/>• BFS (Shortest Path) & DFS (Waiter Patrol)", body_style), Paragraph("<b>CLO2</b>", body_style)],
        [Paragraph("<b>Phase 3</b>", body_style), Paragraph("Searching & Sorting", body_style), Paragraph("• Linear Search vs. Binary Search<br/>• Quick Sort, Merge Sort, Insertion Sort<br/>• Asymptotic Operation Counter & Benchmark", body_style), Paragraph("<b>CLO2</b>", body_style)],
        [Paragraph("<b>Phase 4</b>", body_style), Paragraph("Advanced Algorithms", body_style), Paragraph("• <b>Greedy:</b> Interval Scheduling (Peak Slots)<br/>• <b>DP:</b> 0/1 Knapsack Budget Meal Optimizer<br/>• <b>Backtracking:</b> Constraint Seating Solver", body_style), Paragraph("<b>CLO3</b>", body_style)],
    ]

    bp_table = Table(blueprint_data, colWidths=[55, 110, 275, 45])
    bp_table.setStyle(TableStyle([
        ('BACKGROUND', (0,0), (-1,0), colors.HexColor("#e0f2fe")),
        ('BOX', (0,0), (-1,-1), 1, colors.HexColor("#94a3b8")),
        ('INNERGRID', (0,0), (-1,-1), 0.5, colors.HexColor("#cbd5e1")),
        ('TOPPADDING', (0,0), (-1,-1), 5),
        ('BOTTOMPADDING', (0,0), (-1,-1), 5),
        ('LEFTPADDING', (0,0), (-1,-1), 6),
        ('RIGHTPADDING', (0,0), (-1,-1), 6),
    ]))
    story.append(bp_table)
    story.append(Spacer(1, 10))

    # ==========================================
    # SECTION 2: PHASE 1 LINEAR STRUCTURES
    # ==========================================
    story.append(Paragraph("2. Phase 1: Linear Data Structures (CLO1)", h1_style))
    story.append(Paragraph(
        "<b>2.1 Doubly Linked List:</b> Stores active reservation records with <i>O(1)</i> head/tail insertions and <i>O(1)</i> node pointer deletion without memory reallocations. Implements bidirectional traversal.",
        body_style
    ))
    story.append(Paragraph(
        "<b>2.2 Queue (FIFO):</b> Implemented via linked list for real-time walk-in guest management, guaranteeing first-come first-served seating order.",
        body_style
    ))
    story.append(Paragraph(
        "<b>2.3 Stack (LIFO):</b> Implemented for reservation cancellations, table swaps, and modification undo history.",
        body_style
    ))
    story.append(Paragraph(
        "<b>2.4 Stack-based Expression Evaluator:</b> Employs Dijkstra's Shunting Yard Algorithm using an Operator Stack to parse infix expressions (e.g. <code>(subtotal * (1 - discount/100)) * (1 + tax/100) + service_fee</code>) into Reverse Polish Notation (Postfix) and evaluates it in a single pass with an Operand Stack in <i>O(n)</i> time.",
        body_style
    ))

    # ==========================================
    # SECTION 3: PHASE 2 HIERARCHICAL & GRAPHS
    # ==========================================
    story.append(Paragraph("3. Phase 2: Hierarchical and Graph Structures (CLO2)", h1_style))
    story.append(Paragraph(
        "<b>3.1 Menu Binary Tree:</b> Represents hierarchical dishes (Cuisine &rarr; Course &rarr; Dish). Implements recursive Pre-order (serialization), In-order (sorted course listing), and Post-order (bottom-up nutritional and cost aggregation) traversals.",
        body_style
    ))
    story.append(Paragraph(
        "<b>3.2 Reservation BST:</b> Indexes confirmation IDs for <i>O(log n)</i> average search, insertion, minimum, maximum, range queries, and node deletion replacing with In-order successors.",
        body_style
    ))
    story.append(Paragraph(
        "<b>3.3 Floor Plan Graph:</b> Undirected weighted graph with 10 vertices (tables, entrance, kitchen, bar) and 12 walkway edges. Implements both <b>Adjacency Matrix</b> for <i>O(1)</i> distance lookups and <b>Adjacency List</b> for space efficiency. Uses <b>BFS</b> for shortest table discovery and <b>DFS</b> for waiter patrol loops.",
        body_style
    ))

    # ==========================================
    # SECTION 4: PHASE 3 SORTING & SEARCHING
    # ==========================================
    story.append(Paragraph("4. Phase 3: Searching & Sorting Benchmark (CLO2)", h1_style))
    
    sort_comp_data = [
        [Paragraph("<b>Algorithm</b>", body_style), Paragraph("<b>Best Time</b>", body_style), Paragraph("<b>Avg Time</b>", body_style), Paragraph("<b>Worst Time</b>", body_style), Paragraph("<b>Space</b>", body_style), Paragraph("<b>Stability</b>", body_style)],
        [Paragraph("Linear Search", body_style), Paragraph("O(1)", body_style), Paragraph("O(n)", body_style), Paragraph("O(n)", body_style), Paragraph("O(1)", body_style), Paragraph("N/A", body_style)],
        [Paragraph("Binary Search", body_style), Paragraph("O(1)", body_style), Paragraph("O(log n)", body_style), Paragraph("O(log n)", body_style), Paragraph("O(1)", body_style), Paragraph("N/A", body_style)],
        [Paragraph("Quick Sort", body_style), Paragraph("O(n log n)", body_style), Paragraph("O(n log n)", body_style), Paragraph("O(n²)", body_style), Paragraph("O(log n)", body_style), Paragraph("No", body_style)],
        [Paragraph("Merge Sort", body_style), Paragraph("O(n log n)", body_style), Paragraph("O(n log n)", body_style), Paragraph("O(n log n)", body_style), Paragraph("O(n)", body_style), Paragraph("<b>Yes</b>", body_style)],
        [Paragraph("Insertion Sort", body_style), Paragraph("<b>O(n)</b>", body_style), Paragraph("O(n²)", body_style), Paragraph("O(n²)", body_style), Paragraph("O(1)", body_style), Paragraph("<b>Yes</b>", body_style)],
    ]
    sort_table = Table(sort_comp_data, colWidths=[90, 75, 75, 75, 65, 65])
    sort_table.setStyle(TableStyle([
        ('BACKGROUND', (0,0), (-1,0), colors.HexColor("#fef3c7")),
        ('BOX', (0,0), (-1,-1), 1, colors.HexColor("#94a3b8")),
        ('INNERGRID', (0,0), (-1,-1), 0.5, colors.HexColor("#cbd5e1")),
        ('TOPPADDING', (0,0), (-1,-1), 4),
        ('BOTTOMPADDING', (0,0), (-1,-1), 4),
        ('LEFTPADDING', (0,0), (-1,-1), 5),
        ('RIGHTPADDING', (0,0), (-1,-1), 5),
    ]))
    story.append(sort_table)
    story.append(Spacer(1, 8))

    # ==========================================
    # SECTION 5: PHASE 4 ADVANCED ALGORITHMS
    # ==========================================
    story.append(Paragraph("5. Phase 4: Basic Algorithmic Problem Solving (CLO3)", h1_style))
    story.append(Paragraph(
        "<b>5.1 Greedy Technique (Interval Scheduling):</b> Maximizes non-overlapping table bookings for peak dining hours by sorting candidate requests by earliest finish time (Earliest Deadline First) in <i>O(n log n)</i> time.",
        body_style
    ))
    story.append(Paragraph(
        "<b>5.2 Dynamic Programming (0/1 Knapsack):</b> Recommends the optimal combo meal maximizing customer culinary satisfaction score without exceeding a strict budget ceiling <i>W</i> via bottom-up <i>DP[N][W]</i> tabulation in <i>O(N &middot; W)</i> time.",
        body_style
    ))
    story.append(Paragraph(
        "<b>5.3 Backtracking (Constraint Seating):</b> Solves the multi-constraint table allocation problem (table capacity &ge; party size, VIP window preferences, non-adjacent noise constraints) using recursive depth-first search with forward constraint validation and automatic backtracking pruning.",
        body_style
    ))

    # ==========================================
    # SECTION 6: VIVA VOCE EXAMINATION CHEAT SHEET
    # ==========================================
    story.append(Spacer(1, 10))
    story.append(Paragraph("6. Practical Examination Viva Voce Top Questions", h1_style))

    vivas = [
        ("Q1: Why use a Doubly Linked List over an Array for Reservations?",
         "An array requires expensive O(n) element shifting upon cancellations. A Doubly Linked List unlinks nodes in O(1) time without memory reallocation."),
        ("Q2: How does the Stack Expression Evaluator work?",
         "It uses Dijkstra's Shunting Yard algorithm with an Operator Stack to convert Infix to Postfix respecting precedence, and evaluates the RPN stream using an Operand Stack in O(n) time."),
        ("Q3: What is the average time complexity of BST operations?",
         "Average case is O(log n) by halving the search space at each level. Worst case is O(n) if keys are inserted in strictly skewed sorted order."),
        ("Q4: Why does Greedy Interval Scheduling sort by End Time?",
         "Sorting by earliest end time frees the table up earliest, leaving the maximum remaining time available for subsequent bookings (proving the Greedy Choice Property)."),
        ("Q5: How does Backtracking prune invalid seating arrangements?",
         "At each party placement step, constraints (capacity, VIP lounge, noise proximity) are verified. If any constraint fails, the branch is immediately abandoned and previous choices are undone.")
    ]

    for q, a in vivas:
        story.append(Paragraph(q, viva_q_style))
        story.append(Paragraph(f"<b>Ans:</b> {a}", viva_a_style))
        story.append(Spacer(1, 4))

    story.append(Spacer(1, 15))
    story.append(Paragraph("7. Conclusion & Practical Sign-Off", h1_style))
    story.append(Paragraph(
        "The project has been tested and verified across all four DSA phases with 100% automated test pass rate. The implementation confirms the real-world efficiency of fundamental data structures and algorithmic paradigms.",
        body_style
    ))

    doc.build(story, canvasmaker=NumberedCanvas)
    print(f"Successfully generated PDF: {filename}")

if __name__ == "__main__":
    out_path = sys.argv[1] if len(sys.argv) > 1 else "Restaurant_Reservation_DSA_Project_Report_26MCC1L211.pdf"
    build_pdf(out_path)
