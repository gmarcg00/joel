# -*- coding: utf-8 -*-

from odoo import models, fields, api

class matricula(models.Model):
    _name = 'academia.matricula'
    _description = 'academia.matricula'
    _sql_constaints = [
        'check_importe','CHECK(importe_final > 0)','El importe final debe ser mayor que 0'
    ]

    fecha_matricula = fields.Datetime()
    estado = fields.Selection([
        ('pendiente','Pendiente'),('confirmada','Confirmada'),('cancelada','Cancelada')
        ])
    descuento = fields.Float()
    importe_final = fields.Float(store=True)

    alumno_id = fields.Many2one(
        comodel_name = 'academia.alumno',
        String = 'alumno'
    )

    curso_id = fields.Many2one(
        comodel_name = 'academia.curso',
        String = 'curso'
    )
    
    @api.depends('descuento','curso_id.precio')
    def _value_pc(self):
        for record in self:
            record.importe_final = record.curso_id.precio * record.descuento / 100