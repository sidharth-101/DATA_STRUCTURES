/**
 * Course 26MCC1L211: Data Structures and Algorithms Practical
 * Interactive DSA Canvas and SVG Visualizers Engine
 */

const DSAVisualizer = {

    // =========================================================================
    // PHASE 1: LINEAR STRUCTURES VISUALIZERS
    // =========================================================================
    
    renderLinkedList(containerId, reservations) {
        const container = document.getElementById(containerId);
        if (!container) return;

        if (!reservations || reservations.length === 0) {
            container.innerHTML = `<div style="color:var(--text-dim); text-align:center; padding:2rem;">[ Empty Doubly Linked List: Head -> NULL ]</div>`;
            return;
        }

        let html = `<div class="node-chain">`;
        html += `<div style="color:var(--gold); font-weight:800; font-family:var(--font-mono); font-size:0.8rem; padding:0 0.5rem;">HEAD ➔</div>`;

        reservations.forEach((r, idx) => {
            html += `
                <div class="linked-node">
                    <div class="node-id">Node #${r.id}</div>
                    <div class="node-title">${r.name}</div>
                    <div class="node-sub">Party: ${r.partySize} | ${r.timeSlot}</div>
                    <div style="font-size:0.7rem; color:var(--emerald); margin-top:2px;">T${r.tableId < 10 ? '0'+r.tableId : r.tableId} • $${r.billAmount.toFixed(2)}</div>
                    ${r.isVip ? '<span style="font-size:0.65rem; color:var(--purple); font-weight:800;">★ VIP</span>' : ''}
                </div>
            `;
            if (idx < reservations.length - 1) {
                html += `<div class="node-arrow">⇄</div>`;
            }
        });

        html += `<div style="color:var(--gold); font-weight:800; font-family:var(--font-mono); font-size:0.8rem; padding:0 0.5rem;">➔ TAIL (NULL)</div>`;
        html += `</div>`;
        container.innerHTML = html;
    },

    renderQueue(containerId, waitlist) {
        const container = document.getElementById(containerId);
        if (!container) return;

        if (!waitlist || waitlist.length === 0) {
            container.innerHTML = `<div style="color:var(--text-dim); padding:1rem; text-align:center;">Waiting list is currently empty.</div>`;
            return;
        }

        let html = `<div style="display:flex; align-items:center; gap:0.6rem; overflow-x:auto; padding:0.5rem 0;">`;
        html += `<span style="color:var(--emerald); font-weight:700; font-size:0.78rem; font-family:var(--font-mono);">[FRONT/EXIT] ➔</span>`;

        waitlist.forEach((c, idx) => {
            html += `
                <div style="background:rgba(16,185,129,0.1); border:1px solid rgba(16,185,129,0.4); border-radius:8px; padding:0.5rem 0.8rem; min-width:110px; text-align:center;">
                    <div style="font-weight:700; font-size:0.85rem; color:var(--text-main);">${c.name}</div>
                    <div style="font-size:0.72rem; color:var(--text-muted);">${c.phone}</div>
                    ${c.vip ? '<span style="color:var(--purple); font-size:0.65rem; font-weight:700;">VIP</span>' : ''}
                </div>
            `;
            if (idx < waitlist.length - 1) {
                html += `<span style="color:var(--text-dim);">➔</span>`;
            }
        });

        html += `<span style="color:var(--gold); font-weight:700; font-size:0.78rem; font-family:var(--font-mono);">➔ [REAR/ENQUEUE]</span>`;
        html += `</div>`;
        container.innerHTML = html;
    },

    renderStack(containerId, history) {
        const container = document.getElementById(containerId);
        if (!container) return;

        if (!history || history.length === 0) {
            container.innerHTML = `<div style="color:var(--text-dim); padding:1rem; text-align:center;">Stack is empty.</div>`;
            return;
        }

        let html = `<div style="display:flex; flex-direction:column; gap:0.4rem; max-height:220px; overflow-y:auto;">`;
        history.forEach((h, idx) => {
            const isTop = idx === 0;
            html += `
                <div style="background:${isTop ? 'rgba(245,158,11,0.15)' : 'rgba(255,255,255,0.03)'}; border:1px solid ${isTop ? 'var(--gold)' : 'var(--border-glass)'}; border-radius:6px; padding:0.4rem 0.75rem; font-size:0.8rem; display:flex; justify-content:space-between; align-items:center;">
                    <span style="color:${isTop ? 'var(--gold)' : 'var(--text-main)'}; font-family:var(--font-mono);">${h}</span>
                    ${isTop ? '<span style="background:var(--gold); color:#000; font-size:0.65rem; font-weight:800; padding:1px 6px; border-radius:4px;">TOP</span>' : ''}
                </div>
            `;
        });
        html += `</div>`;
        container.innerHTML = html;
    },

    // =========================================================================
    // PHASE 2: HIERARCHICAL & GRAPH VISUALIZERS
    // =========================================================================

    renderMenuTreeSvg(svgId, activeNodes = [], currentStepIndex = -1) {
        const svg = document.getElementById(svgId);
        if (!svg) return;

        // Tree structure layout coordinates
        const nodes = [
            { id: 1, label: "Grand Menu", x: 350, y: 40, level: 0 },
            { id: 2, label: "Food Delicacies", x: 180, y: 110, parent: 1, level: 1 },
            { id: 3, label: "Beverages & Drinks", x: 520, y: 110, parent: 1, level: 1 },
            { id: 4, label: "Starters & Mains", x: 90, y: 180, parent: 2, level: 2 },
            { id: 5, label: "Specialty Desserts", x: 270, y: 180, parent: 2, level: 2 },
            { id: 6, label: "Hot Brews", x: 440, y: 180, parent: 3, level: 2 },
            { id: 7, label: "Artisan Cocktails", x: 600, y: 180, parent: 3, level: 2 },
            { id: 8, label: "Calamari ($14.5)", x: 45, y: 260, parent: 4, isLeaf: true },
            { id: 9, label: "Ribeye Steak ($38)", x: 135, y: 260, parent: 4, isLeaf: true },
            { id: 10, label: "Lava Cake ($11.5)", x: 225, y: 260, parent: 5, isLeaf: true },
            { id: 11, label: "Tiramisu ($9.5)", x: 315, y: 260, parent: 5, isLeaf: true },
            { id: 12, label: "Espresso ($4.5)", x: 405, y: 260, parent: 6, isLeaf: true },
            { id: 13, label: "Matcha ($6.0)", x: 475, y: 260, parent: 6, isLeaf: true },
            { id: 14, label: "Old Fashioned ($16)", x: 555, y: 260, parent: 7, isLeaf: true },
            { id: 15, label: "Berry Mocktail ($8.5)", x: 645, y: 260, parent: 7, isLeaf: true }
        ];

        let svgContent = `<g>`;
        // Draw Connecting Edges
        nodes.forEach(n => {
            if (n.parent) {
                const p = nodes.find(x => x.id === n.parent);
                if (p) {
                    svgContent += `<line x1="${p.x}" y1="${p.y}" x2="${n.x}" y2="${n.y}" stroke="rgba(255,255,255,0.2)" stroke-width="2" />`;
                }
            }
        });

        // Draw Nodes
        nodes.forEach((n, idx) => {
            const isVisited = activeNodes.some(x => x.id === n.id);
            const isCurrent = currentStepIndex >= 0 && activeNodes[currentStepIndex] && activeNodes[currentStepIndex].id === n.id;
            
            let fill = n.isLeaf ? "rgba(16, 185, 129, 0.2)" : "rgba(30, 41, 59, 0.9)";
            let stroke = n.isLeaf ? "var(--emerald)" : "var(--cyan)";

            if (isCurrent) {
                fill = "var(--gold)";
                stroke = "#ffffff";
            } else if (isVisited) {
                fill = "rgba(245, 158, 11, 0.35)";
                stroke = "var(--gold)";
            }

            const radius = n.isLeaf ? 14 : 18;

            svgContent += `
                <g style="cursor:pointer;" title="${n.label}">
                    <circle cx="${n.x}" cy="${n.y}" r="${radius}" fill="${fill}" stroke="${stroke}" stroke-width="2" />
                    <text x="${n.x}" y="${n.y + 4}" font-size="${n.isLeaf ? '9' : '10'}" font-weight="700" fill="${isCurrent ? '#000' : '#fff'}" text-anchor="middle" font-family="var(--font-sans)">${n.id}</text>
                    <text x="${n.x}" y="${n.y + radius + 12}" font-size="8" fill="var(--text-muted)" text-anchor="middle" font-family="var(--font-sans)">${n.label}</text>
                </g>
            `;
        });

        svgContent += `</g>`;
        svg.innerHTML = svgContent;
    },

    renderFloorGraphSvg(svgId, tableNodes, activePath = [], visitedNodes = []) {
        const svg = document.getElementById(svgId);
        if (!svg) return;

        // Coordinates & Edges for restaurant floor graph
        const vertices = [
            { id: 0, name: "Entrance", zone: "ENTRY", x: 60, y: 190 },
            { id: 1, name: "Table 1 (6P)", zone: "MAIN", x: 180, y: 100 },
            { id: 2, name: "Table 2 (4P)", zone: "MAIN", x: 180, y: 280 },
            { id: 3, name: "Table 3 (2P)", zone: "MAIN", x: 310, y: 100 },
            { id: 4, name: "VIP Booth 1 (8P)", zone: "VIP", x: 310, y: 280 },
            { id: 5, name: "VIP Booth 2 (6P)", zone: "VIP", x: 450, y: 280 },
            { id: 6, name: "Patio 1 (4P)", zone: "PATIO", x: 450, y: 100 },
            { id: 7, name: "Patio 2 (4P)", zone: "PATIO", x: 580, y: 100 },
            { id: 8, name: "Kitchen", zone: "SERVICE", x: 450, y: 360 },
            { id: 9, name: "Bar (10P)", zone: "BAR", x: 580, y: 280 }
        ];

        const edges = [
            [0,1,6], [0,2,6], [1,3,5], [2,4,5], [3,4,8], [3,6,6],
            [4,5,5], [5,8,4], [5,9,7], [6,7,5], [7,9,8], [8,9,6]
        ];

        let svgContent = `<g>`;

        // Draw Edges with distance labels
        edges.forEach(([u, v, w]) => {
            const n1 = vertices[u];
            const n2 = vertices[v];
            
            // Check if edge is in active path
            let isPathEdge = false;
            if (activePath.length > 1) {
                for (let i = 0; i < activePath.length - 1; i++) {
                    if ((activePath[i].id === u && activePath[i+1].id === v) || 
                        (activePath[i].id === v && activePath[i+1].id === u)) {
                        isPathEdge = true;
                        break;
                    }
                }
            }

            const strokeColor = isPathEdge ? "var(--gold)" : "rgba(255,255,255,0.15)";
            const strokeWidth = isPathEdge ? 4 : 2;

            svgContent += `
                <line x1="${n1.x}" y1="${n1.y}" x2="${n2.x}" y2="${n2.y}" stroke="${strokeColor}" stroke-width="${strokeWidth}" />
                <text x="${(n1.x+n2.x)/2}" y="${(n1.y+n2.y)/2 - 4}" font-size="8" fill="var(--text-dim)" text-anchor="middle" font-family="var(--font-mono)">${w}m</text>
            `;
        });

        // Draw Nodes
        vertices.forEach(v => {
            const isVisited = visitedNodes.some(x => x.id === v.id);
            const isInPath = activePath.some(x => x.id === v.id);

            let fill = "rgba(30, 41, 59, 0.95)";
            let stroke = "var(--cyan)";

            if (v.zone === "VIP") stroke = "var(--purple)";
            if (v.zone === "PATIO") stroke = "var(--emerald)";
            if (v.zone === "ENTRY") stroke = "var(--gold)";

            if (isInPath) {
                fill = "var(--gold)";
                stroke = "#ffffff";
            } else if (isVisited) {
                fill = "rgba(6, 182, 212, 0.4)";
            }

            svgContent += `
                <g>
                    <rect x="${v.x - 30}" y="${v.y - 20}" width="60" height="40" rx="8" fill="${fill}" stroke="${stroke}" stroke-width="2" />
                    <text x="${v.x}" y="${v.y - 4}" font-size="9" font-weight="700" fill="${isInPath ? '#000' : '#fff'}" text-anchor="middle" font-family="var(--font-sans)">T${v.id < 10 ? '0'+v.id : v.id}</text>
                    <text x="${v.x}" y="${v.y + 10}" font-size="7.5" fill="${isInPath ? '#000' : 'var(--text-muted)'}" text-anchor="middle" font-family="var(--font-sans)">${v.name.split(' ')[0]}</text>
                </g>
            `;
        });

        svgContent += `</g>`;
        svg.innerHTML = svgContent;
    },

    // =========================================================================
    // PHASE 3: SORTING VISUALIZER
    // =========================================================================

    renderSortingBars(containerId, reservations, activeIndices = [], swapIndices = []) {
        const container = document.getElementById(containerId);
        if (!container || !reservations) return;

        let maxVal = Math.max(...reservations.map(r => r.billAmount), 100);

        let html = `<div class="sorting-bars-container">`;
        reservations.forEach((r, idx) => {
            const heightPct = Math.max(15, (r.billAmount / maxVal) * 100);
            let extraClass = "";
            if (swapIndices.includes(idx)) extraClass = "active-swap";
            else if (activeIndices.includes(idx)) extraClass = "active-compare";

            html += `
                <div class="sort-bar ${extraClass}" style="height:${heightPct}%;" title="#${r.id} | $${r.billAmount}">
                    <span>$${Math.round(r.billAmount)}</span>
                    <span style="font-size:0.6rem; color:rgba(0,0,0,0.6);">#${r.id}</span>
                </div>
            `;
        });
        html += `</div>`;
        container.innerHTML = html;
    },

    // =========================================================================
    // PHASE 4: DP & ALGORITHMIC VISUALIZERS
    // =========================================================================

    renderDPMatrix(containerId, items, budget, dpTable, selectedItems = []) {
        const container = document.getElementById(containerId);
        if (!container || !dpTable) return;

        let html = `<div style="overflow-x:auto;"><table class="styled-table" style="font-size:0.75rem; text-align:center;">`;
        html += `<thead><tr><th>Item / Budget ($)</th>`;
        for (let w = 0; w <= budget; w += 5) {
            html += `<th>$${w}</th>`;
        }
        html += `</tr></thead><tbody>`;

        for (let i = 0; i <= items.length; i++) {
            const itemName = i === 0 ? "0 (Base)" : `#${items[i-1].id} ${items[i-1].name.substring(0, 10)}`;
            html += `<tr><td style="font-weight:700; text-align:left;">${itemName}</td>`;
            for (let w = 0; w <= budget; w += 5) {
                const val = dpTable[i] ? dpTable[i][w] : 0;
                const isSelected = i > 0 && selectedItems.some(x => x.id === items[i-1].id);
                html += `<td style="${isSelected ? 'background:rgba(245,158,11,0.2); color:var(--gold); font-weight:800;' : ''}">${val}</td>`;
            }
            html += `</tr>`;
        }

        html += `</tbody></table></div>`;
        container.innerHTML = html;
    }
};
